package es.indra.paginasamarillas;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.text.Normalizer;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Paginas Amarillas de Indra — version Linux/Java.
 *
 * Busca contactos corporativos y personas de referencia de Indra guardados
 * en un fichero CSV (datos/contactos.csv, formato con ';').
 * Sin dependencias externas: solo la biblioteca estandar de Java (17+).
 *
 * Uso:
 *   java -jar paginas-amarillas-indra.jar [--lang es|en|eu|ast] [--data ruta.csv] buscar <texto...>
 *   java -jar paginas-amarillas-indra.jar listar [--solo-referencias] [--departamento X] [--ciudad Y]
 *   java -jar paginas-amarillas-indra.jar detalle <id>
 *   java -jar paginas-amarillas-indra.jar anadir --nombre "…" --cargo "…" [opciones]
 *   java -jar paginas-amarillas-indra.jar ayuda
 */
public final class Main {

    // ------------------------------------------------------------------ modelo
    record Contacto(int id, String nombre, String cargo, String departamento, String sede,
                    String ciudad, String pais, String telefono, String email, String web,
                    boolean referencia, String notas) {
        String textoBusqueda() {
            return norm(String.join(" ", nombre, cargo, departamento, sede, ciudad, pais,
                                    telefono, email, web, notas, Integer.toString(id)));
        }
        String lineaResumen(String lang) {
            return String.format(Locale.ROOT, "%3d | %s | %s | %s%s",
                    id, nombre, departamento, ciudad,
                    referencia ? "  [" + t(lang, "referencia") + "]" : "");
        }
        String detalle(String lang) {
            StringBuilder sb = new StringBuilder();
            fila(sb, lang, "id", Integer.toString(id));
            fila(sb, lang, "nombre", nombre);
            fila(sb, lang, "cargo", cargo);
            fila(sb, lang, "departamento", departamento);
            fila(sb, lang, "sede", sede);
            fila(sb, lang, "ciudad", ciudad);
            fila(sb, lang, "pais", pais);
            fila(sb, lang, "telefono", telefono);
            fila(sb, lang, "email", email);
            fila(sb, lang, "web", web);
            fila(sb, lang, "referencia", referencia ? t(lang, "si") : t(lang, "no"));
            fila(sb, lang, "notas", notas);
            return sb.toString();
        }
        private static void fila(StringBuilder sb, String lang, String clave, String valor) {
            if (valor != null && !valor.isBlank()) sb.append(String.format(Locale.ROOT, "  %-15s : %s%n", t(lang, clave), valor.trim()));
        }
    }

    record Filtros(String departamento, String ciudad, boolean soloReferencias) {}

    static final String CABECERA = "id;nombre;cargo;departamento;sede;ciudad;pais;telefono;email;web;es_referencia;notas";

    /** Semilla integrada: la aplicacion funciona aunque no encuentre el CSV. */
    static final List<Contacto> SEMILLA = List.of(
        new Contacto(1, "Indra Group - Sede central", "Contacto corporativo", "Corporativo", "Sede central", "Alcobendas (Madrid)", "España", "+34 914 805 002", "", "https://www.indracompany.com/es/contacto", false, "Teléfono público oficial (indracompany.com)."),
        new Contacto(2, "Indra Group - Contacto general", "Formulario web de contacto", "Corporativo", "Sede central", "Alcobendas (Madrid)", "España", "+34 914 805 002", "", "https://www.indracompany.com/es/contacto", false, "Formulario web oficial por áreas."),
        new Contacto(3, "Indra Group - Donde estamos", "Red de oficinas", "Corporativo", "Red global", "", "46 países", "", "", "https://www.indracompany.com/es/donde-estamos", false, "Oficinas en 46 países."),
        new Contacto(4, "Indra - Proteccion de datos", "Delegado de protección de datos (DPO)", "Legal y Cumplimiento", "Sede central", "Alcobendas (Madrid)", "España", "", "dpo@indra.es", "https://www.indracompany.com", false, "Email público del DPO."),
        new Contacto(7, "EJEMPLO Persona de referencia 1", "EJEMPLO - Sustituir por nombre real", "EJEMPLO Departamento", "EJEMPLO Sede", "EJEMPLO Ciudad", "España", "", "", "", true, "Plantilla editable."),
        new Contacto(8, "EJEMPLO Persona de referencia 2", "EJEMPLO - Sustituir por nombre real", "Minsait", "EJEMPLO Sede", "EJEMPLO Ciudad", "España", "", "", "", true, "Plantilla editable.")
    );

    // ------------------------------------------------------------- localizacion
    private static final Map<String, Map<String, String>> L = new LinkedHashMap<>();
    static {
        L.put("es", Map.ofEntries(
            Map.entry("titulo", "PÁGINAS AMARILLAS DE INDRA — Contactos y personas de referencia"),
            Map.entry("uso", "Uso"), Map.entry("comandos", "Comandos"),
            Map.entry("buscar", "buscar <texto...>   Busca por texto libre (nombre, cargo, ciudad, área…)"),
            Map.entry("listar", "listar              Lista todos los contactos (filtros opcionales)"),
            Map.entry("detalle", "detalle <id>        Muestra la ficha completa de un contacto"),
            Map.entry("anadir", "anadir --nombre … --cargo …   Añade un contacto al CSV"),
            Map.entry("ayuda", "ayuda               Muestra esta ayuda"),
            Map.entry("opciones", "Opciones globales (antes del comando): --lang es|en|eu|ast   --data <ruta.csv>"),
            Map.entry("filtros", "Filtros: --departamento X  --ciudad Y  --solo-referencias"),
            Map.entry("resultados", "resultados"), Map.entry("sin_resultados", "Sin resultados para esa búsqueda."),
            Map.entry("anadido", "Contacto añadido"), Map.entry("no_encontrado", "No existe ningún contacto con id"),
            Map.entry("archivo", "Archivo de datos"), Map.entry("semilla", "datos integrados de ejemplo (no se encontró CSV)"),
            Map.entry("id", "ID"), Map.entry("nombre", "Nombre"), Map.entry("cargo", "Cargo"),
            Map.entry("departamento", "Departamento"), Map.entry("sede", "Sede"), Map.entry("ciudad", "Ciudad"),
            Map.entry("pais", "País"), Map.entry("telefono", "Teléfono"), Map.entry("email", "Email"),
            Map.entry("web", "Web"), Map.entry("referencia", "persona de referencia"), Map.entry("notas", "Notas"),
            Map.entry("si", "Sí"), Map.entry("no", "No"),
            Map.entry("error_falta", "Falta: --nombre y --cargo son obligatorios."),
            Map.entry("error_comando", "Comando no reconocido"), Map.entry("error_id", "Uso: detalle <id numérico>"),
            Map.entry("interactivo", "Modo interactivo. Escribe un comando (buscar …, listar, detalle <id>, salir) o 'ayuda'."),
            Map.entry("salir", "salir"), Map.entry("prompt", "> "), Map.entry("contactos", "contactos")
        ));
        L.put("en", Map.ofEntries(
            Map.entry("titulo", "INDRA YELLOW PAGES — Contacts and reference people"),
            Map.entry("uso", "Usage"), Map.entry("comandos", "Commands"),
            Map.entry("buscar", "buscar <text...>   Free-text search (name, role, city, area…)"),
            Map.entry("listar", "listar              Lists every contact (optional filters)"),
            Map.entry("detalle", "detalle <id>        Shows the full record of a contact"),
            Map.entry("anadir", "anadir --name … --role …   Adds a contact to the CSV"),
            Map.entry("ayuda", "ayuda               Shows this help"),
            Map.entry("opciones", "Global options (before the command): --lang es|en|eu|ast   --data <csv path>"),
            Map.entry("filtros", "Filters: --departamento X  --ciudad Y  --solo-referencias"),
            Map.entry("resultados", "results"), Map.entry("sin_resultados", "No results for that search."),
            Map.entry("anadido", "Contact added"), Map.entry("no_encontrado", "No contact with id"),
            Map.entry("archivo", "Data file"), Map.entry("semilla", "built-in sample data (CSV not found)"),
            Map.entry("id", "ID"), Map.entry("nombre", "Name"), Map.entry("cargo", "Role"),
            Map.entry("departamento", "Department"), Map.entry("sede", "Office"), Map.entry("ciudad", "City"),
            Map.entry("pais", "Country"), Map.entry("telefono", "Phone"), Map.entry("email", "Email"),
            Map.entry("web", "Web"), Map.entry("referencia", "reference person"), Map.entry("notas", "Notes"),
            Map.entry("si", "Yes"), Map.entry("no", "No"),
            Map.entry("error_falta", "Missing: --nombre and --cargo are required."),
            Map.entry("error_comando", "Unknown command"), Map.entry("error_id", "Usage: detalle <numeric id>"),
            Map.entry("interactivo", "Interactive mode. Type a command (buscar …, listar, detalle <id>, salir) or 'ayuda'."),
            Map.entry("salir", "exit"), Map.entry("prompt", "> "), Map.entry("contactos", "contacts")
        ));
        L.put("eu", Map.ofEntries(
            Map.entry("titulo", "INDRAren ORRI HORIAK — Harremanetarako datuak eta erreferentziazko pertsonak"),
            Map.entry("uso", "Erabilera"), Map.entry("comandos", "Aginduak"),
            Map.entry("buscar", "buscar <testua…>   Bilaketa libreko testua (izena, kargua, hiria, arloa…)"),
            Map.entry("listar", "listar              Harreman guztiak erakusten ditu (aukerako iragazkiak)"),
            Map.entry("detalle", "detalle <id>        Harreman baten fitxa osoa erakusten du"),
            Map.entry("anadir", "anadir --nombre … --cargo …   Harreman berria CSVra gehitzen du"),
            Map.entry("ayuda", "ayuda               Laguntza hau erakusten du"),
            Map.entry("opciones", "Aukera orokorrak (aginduaren aurretik): --lang es|en|eu|ast   --data <csv bidea>"),
            Map.entry("filtros", "Iragazkiak: --departamento X  --ciudad Y  --solo-referencias"),
            Map.entry("resultados", "emaitzak"), Map.entry("sin_resultados", "Ez dago emaitzarik bilaketa horretarako."),
            Map.entry("anadido", "Harremana gehituta"), Map.entry("no_encontrado", "Ez dago harremanik id honekin"),
            Map.entry("archivo", "Datu-fitxa"), Map.entry("semilla", "barneko adibide-datuak (CSV ez da aurkitu)"),
            Map.entry("id", "ID"), Map.entry("nombre", "Izena"), Map.entry("cargo", "Kargua"),
            Map.entry("departamento", "Saila"), Map.entry("sede", "Egoitza"), Map.entry("ciudad", "Hiria"),
            Map.entry("pais", "Herrialdea"), Map.entry("telefono", "Telefonoa"), Map.entry("email", "Posta elektronikoa"),
            Map.entry("web", "Webgunea"), Map.entry("referencia", "erreferentziazko pertsona"), Map.entry("notas", "Oharrak"),
            Map.entry("si", "Bai"), Map.entry("no", "Ez"),
            Map.entry("error_falta", "Falta: --nombre eta --cargo derrigorrezkoak dira."),
            Map.entry("error_comando", "Agindu ezezaguna"), Map.entry("error_id", "Erabilera: detalle <id zenbakia>"),
            Map.entry("interactivo", "Elkarrekintza modua. Idatzi agindu bat (buscar …, listar, detalle <id>, salir) edo 'ayuda'."),
            Map.entry("salir", "irten"), Map.entry("prompt", "> "), Map.entry("contactos", "harremanak")
        ));
        L.put("ast", Map.ofEntries(
            Map.entry("titulo", "PÁXINES AMARILLES D'INDRA — Contactos y persones de referencia"),
            Map.entry("uso", "Usu"), Map.entry("comandos", "Comandos"),
            Map.entry("buscar", "buscar <testu…>   Busca por testu llibre (nome, cargu, ciudá, área…)"),
            Map.entry("listar", "listar              Amuesa tolos contactos (filtros opcionales)"),
            Map.entry("detalle", "detalle <id>        Amuesa la ficha completa d'un contactu"),
            Map.entry("anadir", "anadir --nombre … --cargo …   Añade un contactu al CSV"),
            Map.entry("ayuda", "ayuda               Amuesa esta ayúda"),
            Map.entry("opciones", "Opciones globales (enantes del comandu): --lang es|en|eu|ast   --data <ruta.csv>"),
            Map.entry("filtros", "Filtros: --departamento X  --ciudad Y  --solo-referencias"),
            Map.entry("resultados", "resultaos"), Map.entry("sin_resultados", "Ensin resultancies pa esa busca."),
            Map.entry("anadido", "Contactu añadíu"), Map.entry("no_encontrado", "Nun hai nengún contactu con id"),
            Map.entry("archivo", "Ficheru de datos"), Map.entry("semilla", "datos integraos d'exemplu (nun s'atopó'l CSV)"),
            Map.entry("id", "ID"), Map.entry("nombre", "Nome"), Map.entry("cargo", "Cargu"),
            Map.entry("departamento", "Departamentu"), Map.entry("sede", "Sede"), Map.entry("ciudad", "Ciudá"),
            Map.entry("pais", "País"), Map.entry("telefono", "Teléfonu"), Map.entry("email", "Corréu"),
            Map.entry("web", "Web"), Map.entry("referencia", "persona de referencia"), Map.entry("notas", "Notes"),
            Map.entry("si", "Sí"), Map.entry("no", "Non"),
            Map.entry("error_falta", "Falta: --nombre y --cargo son obligatorios."),
            Map.entry("error_comando", "Comandu non reconocíu"), Map.entry("error_id", "Usu: detalle <id numéricu>"),
            Map.entry("interactivo", "Manera interactiva. Escribi un comandu (buscar …, listar, detalle <id>, salir) o 'ayuda'."),
            Map.entry("salir", "salir"), Map.entry("prompt", "> "), Map.entry("contactos", "contactos")
        ));
    }
    static String t(String lang, String clave) {
        return L.getOrDefault(lang, L.get("es")).getOrDefault(clave, L.get("es").getOrDefault(clave, clave));
    }

    // ------------------------------------------------------------------- util
    static String norm(String s) {
        if (s == null) return "";
        String n = Normalizer.normalize(s.toLowerCase(Locale.ROOT), Normalizer.Form.NFD);
        return n.replaceAll("\\p{M}+", "").replaceAll("[^a-z0-9@.\\- ]", " ").replaceAll("\\s+", " ").trim();
    }

    static Path resolverDatos(String dataArg) {
        if (dataArg != null) return Path.of(dataArg);
        String env = System.getenv("PAGINAS_AMARILLAS_DATOS");
        if (env != null && !env.isBlank()) return Path.of(env);
        List<Path> candidatos = List.of(
            Path.of("datos/contactos.csv"), Path.of("../datos/contactos.csv"),
            Path.of("../../datos/contactos.csv"), Path.of("./contactos.csv"),
            Path.of("contactos.csv")
        );
        for (Path p : candidatos) if (Files.exists(p)) return p;
        try {
            Path dirJar = Path.of(Main.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            if (Files.isDirectory(dirJar)) dirJar = dirJar.getParent();
            for (Path p : List.of(dirJar.resolve("datos/contactos.csv"), dirJar.resolve("../datos/contactos.csv"),
                                  dirJar.resolve("../../datos/contactos.csv"), dirJar.getParent().resolve("datos/contactos.csv"))) {
                if (p != null && Files.exists(p.normalize())) return p.normalize();
            }
        } catch (Exception ignored) { }
        return null;
    }

    static List<Contacto> cargar(Path ruta) throws IOException {
        if (ruta == null || !Files.exists(ruta)) return new ArrayList<>(SEMILLA);
        List<Contacto> out = new ArrayList<>();
        for (String linea : Files.readAllLines(ruta, StandardCharsets.UTF_8)) {
            String s = linea.trim();
            if (s.isEmpty() || s.startsWith("#") || norm(s).startsWith("id nombre")) continue;
            String[] c = linea.split(";", -1);
            while (c.length < 12) c = Arrays.copyOf(c, 12);
            for (int i = 0; i < c.length; i++) c[i] = c[i] == null ? "" : c[i].trim();
            int id;
            try { id = Integer.parseInt(c[0]); } catch (NumberFormatException e) { continue; }
            boolean ref = norm(c[10]).startsWith("s") || norm(c[10]).equals("si") || norm(c[10]).equals("true") || norm(c[10]).equals("1");
            out.add(new Contacto(id, c[1], c[2], c[3], c[4], c[5], c[6], c[7], c[8], c[9], ref, c[11]));
        }
        out.sort(Comparator.comparingInt(Contacto::id));
        return out;
    }

    static Filtros filtrosDe(List<String> args, Set<Integer> consumidos) {
        String depto = null, ciudad = null; boolean soloRef = false;
        for (int i = 0; i < args.size(); i++) {
            switch (args.get(i)) {
                case "--departamento", "--depto" -> { if (i + 1 < args.size()) { depto = args.get(++i); consumidos.add(i - 1); consumidos.add(i); } }
                case "--ciudad" -> { if (i + 1 < args.size()) { ciudad = args.get(++i); consumidos.add(i - 1); consumidos.add(i); } }
                case "--solo-referencias" -> { soloRef = true; consumidos.add(i); }
                default -> { }
            }
        }
        return new Filtros(depto, ciudad, soloRef);
    }

    static boolean pasaFiltros(Contacto c, Filtros f) {
        if (f.soloReferencias() && !c.referencia()) return false;
        if (f.departamento() != null && !norm(c.departamento()).contains(norm(f.departamento()))) return false;
        if (f.ciudad() != null && !norm(c.ciudad()).contains(norm(f.ciudad()))) return false;
        return true;
    }

    static void imprimirLista(List<Contacto> lista, String lang) {
        if (lista.isEmpty()) { System.out.println(t(lang, "sin_resultados")); return; }
        lista.forEach(c -> System.out.println(c.lineaResumen(lang)));
        System.out.printf(Locale.ROOT, "%n%d %s%n", lista.size(), t(lang, "resultados"));
    }

    static void ayuda(String lang) {
        System.out.println("== " + t(lang, "titulo") + " ==");
        System.out.println(t(lang, "uso") + ": paginas-amarillas-indra [--lang es|en|eu|ast] [--data ruta.csv] <comando>");
        System.out.println("\n" + t(lang, "comandos") + ":");
        for (String k : List.of("buscar", "listar", "detalle", "anadir", "ayuda")) System.out.println("  " + t(lang, k));
        System.out.println("\n" + t(lang, "opciones"));
        System.out.println(t(lang, "filtros"));
    }

    static String valorOpcion(List<String> args, String nombre) {
        for (int i = 0; i + 1 < args.size(); i++) if (args.get(i).equals(nombre)) return args.get(i + 1);
        return null;
    }
    static String valorOpcion(List<String> args, String... nombres) {
        for (String n : nombres) { String v = valorOpcion(args, n); if (v != null) return v; }
        return "";
    }

    static int ejecutar(String[] argv) throws IOException {
        List<String> args = new ArrayList<>(List.of(argv));
        String lang = "es";
        String dataArg = null;
        while (args.size() >= 2 && (args.get(0).equals("--lang") || args.get(0).equals("--data"))) {
            if (args.get(0).equals("--lang")) lang = args.get(1); else dataArg = args.get(1);
            args.remove(0); args.remove(0);
        } // opciones globales solo antes del comando
        if (!L.containsKey(lang)) lang = "es";
        Path ruta = resolverDatos(dataArg);

        if (args.isEmpty()) { // modo interactivo
            System.out.println("== " + t(lang, "titulo") + " ==");
            System.out.println(t(lang, "interactivo"));
            try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
                String linea;
                while (true) {
                    System.out.print(t(lang, "prompt")); System.out.flush();
                    linea = br.readLine(); if (linea == null) break;
                    linea = linea.trim(); if (linea.isEmpty()) continue;
                    if (linea.equals(t(lang, "salir")) || linea.equalsIgnoreCase("salir") || linea.equalsIgnoreCase("exit")) break;
                    String[] partes = linea.split("\\s+");
                    String[] conLang = new String[partes.length + 2];
                    conLang[0] = "--lang"; conLang[1] = lang;
                    System.arraycopy(partes, 0, conLang, 2, partes.length);
                    ejecutar(conLang);
                }
            }
            return 0;
        }

        String cmd = args.get(0).toLowerCase(Locale.ROOT);
        List<String> resto = args.subList(1, args.size());
        if (cmd.equals("ayuda") || cmd.equals("help") || cmd.equals("--help") || cmd.equals("-h")) { ayuda(lang); return 0; }

        List<Contacto> todos = cargar(ruta);
        System.out.println("== " + t(lang, "titulo") + " ==");
        System.out.println(t(lang, "archivo") + ": " + (ruta == null ? t(lang, "semilla") : ruta.normalize()) + "  (" + todos.size() + " " + t(lang, "contactos") + ")");

        switch (cmd) {
            case "buscar" -> {
                Set<Integer> consumidos = new HashSet<>();
                Filtros f = filtrosDe(resto, consumidos);
                List<String> terminos = new ArrayList<>();
                for (int i = 0; i < resto.size(); i++) if (!consumidos.contains(i)) terminos.add(resto.get(i));
                String consulta = norm(String.join(" ", terminos));
                List<Contacto> res = todos.stream()
                    .filter(c -> pasaFiltros(c, f))
                    .filter(c -> consulta.isEmpty() || Arrays.stream(consulta.split(" ")).allMatch(c.textoBusqueda()::contains))
                    .collect(Collectors.toList());
                imprimirLista(res, lang);
                return res.isEmpty() ? 1 : 0;
            }
            case "listar", "lista" -> {
                Set<Integer> consumidos = new HashSet<>();
                Filtros f = filtrosDe(resto, consumidos);
                List<Contacto> res = todos.stream().filter(c -> pasaFiltros(c, f)).collect(Collectors.toList());
                imprimirLista(res, lang);
                return 0;
            }
            case "detalle" -> {
                if (resto.isEmpty()) { System.out.println(t(lang, "error_id")); return 2; }
                int id;
                try { id = Integer.parseInt(resto.get(0)); } catch (NumberFormatException e) { System.out.println(t(lang, "error_id")); return 2; }
                final int buscado = id;
                Optional<Contacto> c = todos.stream().filter(x -> x.id() == buscado).findFirst();
                if (c.isEmpty()) { System.out.println(t(lang, "no_encontrado") + " " + id); return 1; }
                System.out.println(c.get().detalle(lang));
                return 0;
            }
            case "anadir", "añadir" -> {
                String nombre = valorOpcion(resto, "--nombre", "--name");
                String cargo = valorOpcion(resto, "--cargo", "--role");
                if (nombre.isBlank() || cargo.isBlank()) { System.out.println(t(lang, "error_falta")); return 2; }
                Path destino = (ruta != null ? ruta : Path.of("datos/contactos.csv"));
                if (ruta == null || !Files.exists(destino)) {
                    if (destino.getParent() != null) Files.createDirectories(destino.getParent());
                    StringBuilder sb = new StringBuilder(CABECERA + "\n");
                    for (Contacto c : (ruta == null ? SEMILLA : todos)) sb.append(aCsv(c)).append("\n");
                    Files.writeString(destino, sb.toString(), StandardCharsets.UTF_8);
                }
                int nuevoId = todos.stream().mapToInt(Contacto::id).max().orElse(0) + 1;
                boolean ref = norm(valorOpcion(resto, "--referencia", "--reference")).startsWith("s")
                           || norm(valorOpcion(resto, "--referencia", "--reference")).equals("si");
                Contacto nuevo = new Contacto(nuevoId, nombre, cargo,
                    valorOpcion(resto, "--departamento", "--department"), valorOpcion(resto, "--sede", "--office"),
                    valorOpcion(resto, "--ciudad", "--city"), valorOpcion(resto, "--pais", "--country"),
                    valorOpcion(resto, "--telefono", "--phone"), valorOpcion(resto, "--email"),
                    valorOpcion(resto, "--web"), ref, valorOpcion(resto, "--notas", "--notes"));
                Files.writeString(destino, aCsv(nuevo) + "\n", StandardCharsets.UTF_8, StandardOpenOption.APPEND);
                System.out.println(t(lang, "anadido") + ": " + nuevo.detalle(lang).replaceAll("\\R", " | "));
                return 0;
            }
            default -> {
                System.out.println(t(lang, "error_comando") + ": " + cmd);
                ayuda(lang);
                return 2;
            }
        }
    }

    static String aCsv(Contacto c) {
        String[] campos = { Integer.toString(c.id()), c.nombre(), c.cargo(), c.departamento(), c.sede(), c.ciudad(),
                            c.pais(), c.telefono(), c.email(), c.web(), c.referencia() ? "s" : "n", c.notas() };
        return Arrays.stream(campos).map(v -> v == null ? "" : v.replace(";", ",")).collect(Collectors.joining(";"));
    }

    public static void main(String[] argv) {
        int codigo;
        try { codigo = ejecutar(argv); }
        catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            codigo = 3;
        }
        System.exit(codigo);
    }
}
