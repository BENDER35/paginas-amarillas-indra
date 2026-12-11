using System.Globalization;
using System.Text;
using System.Text.RegularExpressions;

// Paginas Amarillas de Indra — version Windows/.NET (consola)
// Busca contactos corporativos y personas de referencia de Indra en datos/contactos.csv (';').
// Sin paquetes externos: solo la biblioteca estandar de .NET 8+.
//
//   PaginasAmarillasIndra.exe [--lang es|en|eu|ast] [--data ruta.csv] buscar <texto...>
//   PaginasAmarillasIndra.exe listar [--solo-referencias] [--departamento X] [--ciudad Y]
//   PaginasAmarillasIndra.exe detalle <id>
//   PaginasAmarillasIndra.exe anadir --nombre "…" --cargo "…" [opciones]
//   PaginasAmarillasIndra.exe ayuda

const string Cabecera = "id;nombre;cargo;departamento;sede;ciudad;pais;telefono;email;web;es_referencia;notas";

var L = new Dictionary<string, Dictionary<string, string>>
{
    ["es"] = new()
    {
        ["titulo"]="PÁGINAS AMARILLAS DE INDRA — Contactos y personas de referencia",
        ["uso"]="Uso", ["comandos"]="Comandos",
        ["buscar"]="buscar <texto...>   Busca por texto libre (nombre, cargo, ciudad, área…)",
        ["listar"]="listar              Lista todos los contactos (filtros opcionales)",
        ["detalle"]="detalle <id>        Muestra la ficha completa de un contacto",
        ["anadir"]="anadir --nombre … --cargo …   Añade un contacto al CSV",
        ["ayuda"]="ayuda               Muestra esta ayuda",
        ["opciones"]="Opciones globales (antes del comando): --lang es|en|eu|ast   --data <ruta.csv>",
        ["filtros"]="Filtros: --departamento X  --ciudad Y  --solo-referencias",
        ["resultados"]="resultados", ["sin_resultados"]="Sin resultados para esa búsqueda.",
        ["anadido"]="Contacto añadido", ["no_encontrado"]="No existe ningún contacto con id",
        ["archivo"]="Archivo de datos", ["semilla"]="datos integrados de ejemplo (no se encontró CSV)",
        ["id"]="ID", ["nombre"]="Nombre", ["cargo"]="Cargo", ["departamento"]="Departamento",
        ["sede"]="Sede", ["ciudad"]="Ciudad", ["pais"]="País", ["telefono"]="Teléfono", ["email"]="Email",
        ["web"]="Web", ["referencia"]="persona de referencia", ["notas"]="Notas",
        ["si"]="Sí", ["no"]="No",
        ["error_falta"]="Falta: --nombre y --cargo son obligatorios.",
        ["error_comando"]="Comando no reconocido", ["error_id"]="Uso: detalle <id numérico>",
        ["interactivo"]="Modo interactivo. Escribe un comando (buscar …, listar, detalle <id>, salir) o 'ayuda'.",
        ["salir"]="salir", ["prompt"]="> ", ["contactos"]="contactos",
    },
    ["en"] = new()
    {
        ["titulo"]="INDRA YELLOW PAGES — Contacts and reference people",
        ["uso"]="Usage", ["comandos"]="Commands",
        ["buscar"]="buscar <text...>   Free-text search (name, role, city, area…)",
        ["listar"]="listar              Lists every contact (optional filters)",
        ["detalle"]="detalle <id>        Shows the full record of a contact",
        ["anadir"]="anadir --name … --role …   Adds a contact to the CSV",
        ["ayuda"]="ayuda               Shows this help",
        ["opciones"]="Global options (before the command): --lang es|en|eu|ast   --data <csv path>",
        ["filtros"]="Filters: --departamento X  --ciudad Y  --solo-referencias",
        ["resultados"]="results", ["sin_resultados"]="No results for that search.",
        ["anadido"]="Contact added", ["no_encontrado"]="No contact with id",
        ["archivo"]="Data file", ["semilla"]="built-in sample data (CSV not found)",
        ["id"]="ID", ["nombre"]="Name", ["cargo"]="Role", ["departamento"]="Department",
        ["sede"]="Office", ["ciudad"]="City", ["pais"]="Country", ["telefono"]="Phone", ["email"]="Email",
        ["web"]="Web", ["referencia"]="reference person", ["notas"]="Notes",
        ["si"]="Yes", ["no"]="No",
        ["error_falta"]="Missing: --nombre and --cargo are required.",
        ["error_comando"]="Unknown command", ["error_id"]="Usage: detalle <numeric id>",
        ["interactivo"]="Interactive mode. Type a command (buscar …, listar, detalle <id>, salir) or 'ayuda'.",
        ["salir"]="exit", ["prompt"]="> ", ["contactos"]="contacts",
    },
    ["eu"] = new()
    {
        ["titulo"]="INDRAren ORRI HORIAK — Harremanetarako datuak eta erreferentziazko pertsonak",
        ["uso"]="Erabilera", ["comandos"]="Aginduak",
        ["buscar"]="buscar <testua…>   Bilaketa libreko testua (izena, kargua, hiria, arloa…)",
        ["listar"]="listar              Harreman guztiak erakusten ditu (aukerako iragazkiak)",
        ["detalle"]="detalle <id>        Harreman baten fitxa osoa erakusten du",
        ["anadir"]="anadir --nombre … --cargo …   Harreman berria CSVra gehitzen du",
        ["ayuda"]="ayuda               Laguntza hau erakusten du",
        ["opciones"]="Aukera orokorrak (aginduaren aurretik): --lang es|en|eu|ast   --data <csv bidea>",
        ["filtros"]="Iragazkiak: --departamento X  --ciudad Y  --solo-referencias",
        ["resultados"]="emaitzak", ["sin_resultados"]="Ez dago emaitzarik bilaketa horretarako.",
        ["anadido"]="Harremana gehituta", ["no_encontrado"]="Ez dago harremanik id honekin",
        ["archivo"]="Datu-fitxa", ["semilla"]="barneko adibide-datuak (CSV ez da aurkitu)",
        ["id"]="ID", ["nombre"]="Izena", ["cargo"]="Kargua", ["departamento"]="Saila",
        ["sede"]="Egoitza", ["ciudad"]="Hiria", ["pais"]="Herrialdea", ["telefono"]="Telefonoa", ["email"]="Posta elektronikoa",
        ["web"]="Webgunea", ["referencia"]="erreferentziazko pertsona", ["notas"]="Oharrak",
        ["si"]="Bai", ["no"]="Ez",
        ["error_falta"]="Falta: --nombre eta --cargo derrigorrezkoak dira.",
        ["error_comando"]="Agindu ezezaguna", ["error_id"]="Erabilera: detalle <id zenbakia>",
        ["interactivo"]="Elkarrekintza modua. Idatzi agindu bat (buscar …, listar, detalle <id>, salir) edo 'ayuda'.",
        ["salir"]="irten", ["prompt"]="> ", ["contactos"]="harremanak",
    },
    ["ast"] = new()
    {
        ["titulo"]="PÁXINES AMARILLES D'INDRA — Contactos y persones de referencia",
        ["uso"]="Usu", ["comandos"]="Comandos",
        ["buscar"]="buscar <testu…>   Busca por testu llibre (nome, cargu, ciudá, área…)",
        ["listar"]="listar              Amuesa tolos contactos (filtros opcionales)",
        ["detalle"]="detalle <id>        Amuesa la ficha completa d'un contactu",
        ["anadir"]="anadir --nombre … --cargo …   Añade un contactu al CSV",
        ["ayuda"]="ayuda               Amuesa esta ayúda",
        ["opciones"]="Opciones globales (enantes del comandu): --lang es|en|eu|ast   --data <ruta.csv>",
        ["filtros"]="Filtros: --departamento X  --ciudad Y  --solo-referencias",
        ["resultados"]="resultaos", ["sin_resultados"]="Ensin resultancies pa esa busca.",
        ["anadido"]="Contactu añadíu", ["no_encontrado"]="Nun hai nengún contactu con id",
        ["archivo"]="Ficheru de datos", ["semilla"]="datos integraos d'exemplu (nun s'atopó'l CSV)",
        ["id"]="ID", ["nombre"]="Nome", ["cargo"]="Cargu", ["departamento"]="Departamentu",
        ["sede"]="Sede", ["ciudad"]="Ciudá", ["pais"]="País", ["telefono"]="Teléfonu", ["email"]="Corréu",
        ["web"]="Web", ["referencia"]="persona de referencia", ["notas"]="Notes",
        ["si"]="Sí", ["no"]="Non",
        ["error_falta"]="Falta: --nombre y --cargo son obligatorios.",
        ["error_comando"]="Comandu non reconocíu", ["error_id"]="Usu: detalle <id numéricu>",
        ["interactivo"]="Manera interactiva. Escribi un comandu (buscar …, listar, detalle <id>, salir) o 'ayuda'.",
        ["salir"]="salir", ["prompt"]="> ", ["contactos"]="contactos",
    },
};
string T(string lang, string clave) =>
    L.TryGetValue(lang, out var d) && d.TryGetValue(clave, out var v) ? v
    : L["es"].TryGetValue(clave, out var v2) ? v2 : clave;

static string Norm(string? s)
{
    if (string.IsNullOrWhiteSpace(s)) return "";
    var n = s.ToLowerInvariant().Normalize(NormalizationForm.FormD);
    var sb = new StringBuilder();
    foreach (var ch in n)
        if (CharUnicodeInfo.GetUnicodeCategory(ch) != UnicodeCategory.NonSpacingMark) sb.Append(ch);
    var t = Regex.Replace(sb.ToString(), "[^a-z0-9@.\\- ]", " ");
    return Regex.Replace(t, "\\s+", " ").Trim();
}

var semilla = new List<Contacto>
{
    new(1, "Indra Group - Sede central", "Contacto corporativo", "Corporativo", "Sede central", "Alcobendas (Madrid)", "España", "+34 914 805 002", "", "https://www.indracompany.com/es/contacto", false, "Teléfono público oficial (indracompany.com)."),
    new(2, "Indra Group - Contacto general", "Formulario web de contacto", "Corporativo", "Sede central", "Alcobendas (Madrid)", "España", "+34 914 805 002", "", "https://www.indracompany.com/es/contacto", false, "Formulario web oficial por áreas."),
    new(3, "Indra Group - Donde estamos", "Red de oficinas", "Corporativo", "Red global", "", "46 países", "", "", "https://www.indracompany.com/es/donde-estamos", false, "Oficinas en 46 países."),
    new(4, "Indra - Proteccion de datos", "Delegado de protección de datos (DPO)", "Legal y Cumplimiento", "Sede central", "Alcobendas (Madrid)", "España", "", "dpo@indra.es", "https://www.indracompany.com", false, "Email público del DPO."),
    new(7, "EJEMPLO Persona de referencia 1", "EJEMPLO - Sustituir por nombre real", "EJEMPLO Departamento", "EJEMPLO Sede", "EJEMPLO Ciudad", "España", "", "", "", true, "Plantilla editable."),
    new(8, "EJEMPLO Persona de referencia 2", "EJEMPLO - Sustituir por nombre real", "Minsait", "EJEMPLO Sede", "EJEMPLO Ciudad", "España", "", "", "", true, "Plantilla editable."),
};

string? ResolverDatos(string? dataArg)
{
    if (!string.IsNullOrEmpty(dataArg)) return dataArg;
    var env = Environment.GetEnvironmentVariable("PAGINAS_AMARILLAS_DATOS");
    if (!string.IsNullOrEmpty(env)) return env;
    var candidatos = new[]
    {
        Path.Combine("datos", "contactos.csv"), Path.Combine("..", "datos", "contactos.csv"),
        Path.Combine("..", "..", "datos", "contactos.csv"), "contactos.csv",
        Path.Combine(AppContext.BaseDirectory, "datos", "contactos.csv"),
        Path.Combine(AppContext.BaseDirectory, "..", "datos", "contactos.csv"),
        Path.Combine(AppContext.BaseDirectory, "..", "..", "datos", "contactos.csv"),
        Path.Combine(AppContext.BaseDirectory, "..", "..", "..", "datos", "contactos.csv"),
        Path.Combine(AppContext.BaseDirectory, "..", "..", "..", "..", "datos", "contactos.csv"),
    };
    foreach (var c in candidatos)
        if (File.Exists(c)) return Path.GetFullPath(c);
    return null;
}

List<Contacto> Cargar(string? ruta)
{
    if (ruta == null || !File.Exists(ruta)) return new List<Contacto>(semilla);
    var salida = new List<Contacto>();
    foreach (var linea in File.ReadAllLines(ruta, Encoding.UTF8))
    {
        var s = linea.Trim();
        if (s.Length == 0 || s.StartsWith("#") || Norm(s).StartsWith("id nombre")) continue;
        var c = linea.Split(';');
        if (c.Length < 12) Array.Resize(ref c, 12);
        for (int i = 0; i < c.Length; i++) c[i] = (c[i] ?? "").Trim();
        if (!int.TryParse(c[0], out var id)) continue;
        var refNorm = Norm(c[10]);
        bool referencia = refNorm.StartsWith("s") || refNorm is "si" or "true" or "1";
        salida.Add(new Contacto(id, c[1], c[2], c[3], c[4], c[5], c[6], c[7], c[8], c[9], referencia, c[11]));
    }
    salida.Sort((a, b) => a.Id.CompareTo(b.Id));
    return salida;
}

string ValorOpcion(List<string> args, params string[] nombres)
{
    foreach (var n in nombres)
        for (int i = 0; i + 1 < args.Count; i++)
            if (args[i] == n) return args[i + 1];
    return "";
}

void Ayuda(string lang)
{
    Console.WriteLine($"== {T(lang, "titulo")} ==");
    Console.WriteLine($"{T(lang, "uso")}: paginas-amarillas-indra [--lang es|en|eu|ast] [--data ruta.csv] <comando>");
    Console.WriteLine($"\n{T(lang, "comandos")}:");
    foreach (var k in new[] { "buscar", "listar", "detalle", "anadir", "ayuda" }) Console.WriteLine($"  {T(lang, k)}");
    Console.WriteLine($"\n{T(lang, "opciones")}");
    Console.WriteLine(T(lang, "filtros"));
}

void ImprimirLista(IEnumerable<Contacto> lista, string lang)
{
    var l = lista.ToList();
    if (l.Count == 0) { Console.WriteLine(T(lang, "sin_resultados")); return; }
    foreach (var c in l)
        Console.WriteLine($"{c.Id,3} | {c.Nombre} | {c.Departamento} | {c.Ciudad}{(c.Referencia ? "  [" + T(lang, "referencia") + "]" : "")}");
    Console.WriteLine($"\n{l.Count} {T(lang, "resultados")}");
}

string Detalle(Contacto c, string lang)
{
    var sb = new StringBuilder();
    void Fila(string clave, string valor)
    {
        if (!string.IsNullOrWhiteSpace(valor)) sb.AppendLine($"  {T(lang, clave),-15} : {valor.Trim()}");
    }
    Fila("id", c.Id.ToString(CultureInfo.InvariantCulture));
    Fila("nombre", c.Nombre); Fila("cargo", c.Cargo); Fila("departamento", c.Departamento);
    Fila("sede", c.Sede); Fila("ciudad", c.Ciudad); Fila("pais", c.Pais);
    Fila("telefono", c.Telefono); Fila("email", c.Email); Fila("web", c.Web);
    Fila("referencia", c.Referencia ? T(lang, "si") : T(lang, "no"));
    Fila("notas", c.Notas);
    return sb.ToString();
}

int Ejecutar(string[] argv)
{
    var args = new List<string>(argv);
    var lang = "es"; string? dataArg = null;
    while (args.Count >= 2 && (args[0] == "--lang" || args[0] == "--data"))
    {
        if (args[0] == "--lang") lang = args[1]; else dataArg = args[1];
        args.RemoveRange(0, 2);
    }
    if (!L.ContainsKey(lang)) lang = "es";
    var ruta = ResolverDatos(dataArg);

    if (args.Count == 0)
    {
        Console.WriteLine($"== {T(lang, "titulo")} ==");
        Console.WriteLine(T(lang, "interactivo"));
        string? linea;
        while (true)
        {
            Console.Write(T(lang, "prompt"));
            linea = Console.In.ReadLine(); if (linea == null) break;
            linea = linea.Trim(); if (linea.Length == 0) continue;
            if (linea.Equals(T(lang, "salir"), StringComparison.OrdinalIgnoreCase)
                || linea.Equals("salir", StringComparison.OrdinalIgnoreCase)
                || linea.Equals("exit", StringComparison.OrdinalIgnoreCase)) break;
            var partes = Regex.Split(linea, "\\s+");
            Ejecutar(partes);
        }
        return 0;
    }

    var cmd = args[0].ToLowerInvariant();
    var resto = args.Skip(1).ToList();
    if (cmd is "ayuda" or "help" or "--help" or "-h") { Ayuda(lang); return 0; }

    var todos = Cargar(ruta);
    Console.WriteLine($"== {T(lang, "titulo")} ==");
    Console.WriteLine($"{T(lang, "archivo")}: {(ruta == null ? T(lang, "semilla") : Path.GetFullPath(ruta))}  ({todos.Count} {T(lang, "contactos")})");

    // Filtros comunes
    string? depto = null, ciudad = null; bool soloRef = false;
    var consumidos = new HashSet<int>();
    for (int i = 0; i < resto.Count; i++)
    {
        if ((resto[i] is "--departamento" or "--depto") && i + 1 < resto.Count) { depto = resto[i + 1]; consumidos.Add(i); consumidos.Add(i + 1); }
        else if (resto[i] == "--ciudad" && i + 1 < resto.Count) { ciudad = resto[i + 1]; consumidos.Add(i); consumidos.Add(i + 1); }
        else if (resto[i] == "--solo-referencias") { soloRef = true; consumidos.Add(i); }
    }
    bool Pasa(Contacto c) =>
        (!soloRef || c.Referencia) &&
        (depto == null || Norm(c.Departamento).Contains(Norm(depto))) &&
        (ciudad == null || Norm(c.Ciudad).Contains(Norm(ciudad)));

    switch (cmd)
    {
        case "buscar":
        {
            var terminos = resto.Where((_, i) => !consumidos.Contains(i)).ToList();
            var consulta = Norm(string.Join(" ", terminos));
            var res = todos.Where(Pasa).Where(c => consulta.Length == 0
                || consulta.Split(' ').All(t => c.TextoBusqueda().Contains(t))).ToList();
            ImprimirLista(res, lang);
            return res.Count == 0 ? 1 : 0;
        }
        case "listar":
        case "lista":
            ImprimirLista(todos.Where(Pasa), lang);
            return 0;
        case "detalle":
        {
            if (resto.Count == 0 || !int.TryParse(resto[0], out var id)) { Console.WriteLine(T(lang, "error_id")); return 2; }
            var c = todos.FirstOrDefault(x => x.Id == id);
            if (c == null) { Console.WriteLine($"{T(lang, "no_encontrado")} {id}"); return 1; }
            Console.Write(Detalle(c, lang));
            return 0;
        }
        case "anadir":
        case "añadir":
        {
            var nombre = ValorOpcion(resto, "--nombre", "--name");
            var cargo = ValorOpcion(resto, "--cargo", "--role");
            if (string.IsNullOrWhiteSpace(nombre) || string.IsNullOrWhiteSpace(cargo))
            { Console.WriteLine(T(lang, "error_falta")); return 2; }
            var destino = ruta ?? Path.Combine("datos", "contactos.csv");
            if (ruta == null || !File.Exists(destino))
            {
                Directory.CreateDirectory(Path.GetDirectoryName(Path.GetFullPath(destino))!);
                var sb = new StringBuilder(Cabecera + "\n");
                foreach (var c in (ruta == null ? semilla : todos)) sb.AppendLine(c.A_csv());
                File.WriteAllText(destino, sb.ToString(), Encoding.UTF8);
            }
            var nuevoId = (todos.Count == 0 ? 0 : todos.Max(c => c.Id)) + 1;
            var refTxt = Norm(ValorOpcion(resto, "--referencia", "--reference"));
            var nuevo = new Contacto(nuevoId, nombre, cargo,
                ValorOpcion(resto, "--departamento", "--department"), ValorOpcion(resto, "--sede", "--office"),
                ValorOpcion(resto, "--ciudad", "--city"), ValorOpcion(resto, "--pais", "--country"),
                ValorOpcion(resto, "--telefono", "--phone"), ValorOpcion(resto, "--email"),
                ValorOpcion(resto, "--web"), refTxt.StartsWith("s") || refTxt == "si",
                ValorOpcion(resto, "--notas", "--notes"));
            File.AppendAllText(destino, nuevo.A_csv() + "\n", Encoding.UTF8);
            Console.WriteLine($"{T(lang, "anadido")}: {Detalle(nuevo, lang).Replace("\n", " | ")}");
            return 0;
        }
        default:
            Console.WriteLine($"{T(lang, "error_comando")}: {cmd}");
            Ayuda(lang);
            return 2;
    }
}

try { return Ejecutar(args); }
catch (Exception e) { Console.Error.WriteLine($"Error: {e.Message}"); return 3; }

// Declaracion de tipo (debe ir al final en programas top-level de C#)
record Contacto(int Id, string Nombre, string Cargo, string Departamento, string Sede, string Ciudad,
                string Pais, string Telefono, string Email, string Web, bool Referencia, string Notas)
{
    public string TextoBusqueda()
    {
        // Normalizacion propia (equivalente a Norm()): minusculas y sin acentos
        var texto = string.Join(" ", Nombre, Cargo, Departamento, Sede, Ciudad,
            Pais, Telefono, Email, Web, Notas, Id.ToString(CultureInfo.InvariantCulture));
        var n = texto.ToLowerInvariant().Normalize(NormalizationForm.FormD);
        var sb = new StringBuilder();
        foreach (var ch in n)
            if (CharUnicodeInfo.GetUnicodeCategory(ch) != UnicodeCategory.NonSpacingMark) sb.Append(ch);
        var t = Regex.Replace(sb.ToString(), "[^a-z0-9@.\\- ]", " ");
        return Regex.Replace(t, "\\s+", " ").Trim();
    }
    public string A_csv() => string.Join(";", new[]
    {
        Id.ToString(CultureInfo.InvariantCulture), Nombre, Cargo, Departamento, Sede, Ciudad, Pais,
        Telefono, Email, Web, Referencia ? "s" : "n", Notas
    }.Select(v => (v ?? "").Replace(";", ",")));
}

