# 🎓 Guía didáctica — Páxines Amarilles d'Indra (Asturianu / Bable)

Una guía pasu a pasu pa deprender el programa **faciendo**: cada llección termina con un exerciciu.
Nun necesitas saber programar pa usalu; si quies dir más allá, la Llección 8 esplíca cómo recompilar el códigu.

**Índiz:** 1 Qué ye · 2 Requisitos · 3 Primer executu · 4 Buscar · 5 Filtrar y ver detalles · 6 Añadir contactos · 7 Llingües · 8 Compilar dende'l códigu · 9 Espeyu GitHub↔GitLab · 10 Problemes frecuentes · 11 Privacidá · Exercicios finales

---

## Llección 1 — Qué ye esti programa

Imaxina una **axenda telefónica d'empresa** (`datos/contactos.csv`) con dos «buscadores» que lleen esa mesma axenda:

- 🐧 **Linux/Java** (`linux-java/`) — el «buscador» pa Linux.
- 🪟 **Windows/.NET** (`windows-dotnet/`) — el «buscador» pa Windows.

Dambos faen exactamente lo mesmo: si deprendes unu, sabes usar l'otru. L'axendu ye un ficheru de testu (CSV) que puedes abrir con cualesquier editor o con Excel/LibreOffice Calc.

## Llección 2 — Requisitos

| Sistema | Necesites | Comandu típicu d'instalación |
|---|---|---|
| Linux | Java 17 o superior | `sudo apt install default-jdk` (Debian/Ubuntu) |
| Windows | .NET SDK 8 o superior | Descárgalu de <https://dotnet.microsoft.com/download> |

Comprueba la to instalación: `java -version` (en Linux) o `dotnet --info` (en Windows).

## Llección 3 — Primer executu

```bash
./linux-java/build.sh     # Linux: compila'l .jar (solo la primer vez)
./buscar.sh listar        # llista toda l'axenda
```
```bat
windows-dotnet\compilar.bat
buscar.cmd listar
```

Vas ver una llinia por contactu: `id | nome | departamentu | ciudá`. Les persones de referencia lleven la marca `[persona de referencia]`.

> 💡 **Trucu:** si executas `./buscar.sh` **ensin argumentos**, entres en *manera interactiva*: escribi comandos y `salir` pa terminar. Ideal pa practicar ensin alcordate de la sintaxis.

## Llección 4 — Buscar

```bash
./buscar.sh buscar minsait          # por nome, cargu, departamentu, ciudá…
./buscar.sh buscar proteccion       # SIN tilde tamién funciona («protección»)
./buscar.sh buscar ALCOBENDAS       # les MAYÚSCULES nun importen
./buscar.sh buscar defensa madrid   # delles palabres = toes han coincidir
./buscar.sh buscar zzznada          # «Ensin resultancies…» y códigu de salida 1
```

La busca **normaliza** el testu (minúscules, ensin tildes) en dambos programes, por eso `proteccion`, `Protección` y `PROTECCIÓN` atopen lo mesmo.

## Llección 5 — Filtrar, llistar y ver el detalle

```bash
./buscar.sh listar --solo-referencias                 # solo persones de referencia
./buscar.sh buscar ejemplo --departamento minsait     # testu + filtru por departamentu
./buscar.sh listar --ciudad Vitoria                   # filtru por ciudá
./buscar.sh detalle 4                                 # ficha completa del nᵘ 4 (DPO)
```

El `detalle` amuesa tolos campos nun vacíos. Repáres que'l contactu 1 tien el teléfonu públicu oficial `+34 914 805 002` publicáu en indracompany.com.

## Llección 6 — Añadir contactos y persones de referencia

Forma rápida (recomendada):

```bash
./buscar.sh anadir --nombre "Ada Exemplu" --cargo "Xefa de proyeutu" \
  --departamento Minsait --ciudad Vitoria --pais España \
  --telefono "+34 910 000 000" --email "ada@indra.es" --referencia si \
  --notas "Persona de referencia del equipu X"
```

Forma manual: abre `datos/contactos.csv`, añade una fila con **12 campos dixebraos por `;`** y guarda en UTF-8:

```
13;Ada Exemplu;Xefa de proyeutu;Minsait;Oficina Central;Vitoria;España;+34 910 000 000;ada@indra.es;;s;Persona de referencia del equipu X
```

⚠️ **Nunca uses `;` dientro d'un campu** (por exemplu nes notes): rompería'l númberu de columnes. Usa comes o «y».
Si nun atopes un CSV, el programa usa datos integraos d'exemplu y al añdir crea `datos/contactos.csv` automáticamente.

## Llección 7 — Llingües de la interfaz

```bash
./buscar.sh --lang es buscar minsait   # español (por defeutu)
./buscar.sh --lang en buscar minsait   # English
./buscar.sh --lang eu buscar minsait   # euskera
./buscar.sh --lang ast buscar minsait  # asturianu / bable
```

L'opción `--lang` va **siempres enantes** del comandu. Los nomes de los comandos y filtros (`buscar`, `listar`, `--solo-referencias`…) son los mesmos nes 4 llingües pa nun tener qu'aprender dos sintaxis.

## Llección 8 — Compilar dende'l códigu (pa curiosos)

- **Java:** `./linux-java/build.sh` usa `javac`+`jar` (ensin descargar nada). Si tienes Maven: `cd linux-java && mvn package`.
- **.NET:** `dotnet publish windows-dotnet -c Release` (o `windows-dotnet\compilar.bat`). En Linux tamién puedes xenerar el `.exe` de Windows:
  `dotnet publish windows-dotnet -r win-x64 -c Release --self-contained true -o publish-win` (exe autónomu, ensin instalar .NET nel destín).
- **Datos esternos:** `--data otra/ruta.csv` o la variable `PAGINAS_AMARILLAS_DATOS=/ruta/contactos.csv`.

## Llección 9 — Espeyu bidireccional GitHub ↔ GitLab (cómo funciona)

Esti proyeutu vive en dos sitios a la vez y se sincroniza solo:

1. **GitHub → GitLab:** GitLab tien un *pull mirror* dende GitHub; amás, el workflow `.github/workflows/mirror-to-gitlab.yml` empuja cada commit de `main` a GitLab.
2. **GitLab → GitHub:** GitLab tien un *push mirror* nativu por SSH hacia GitHub (nun consume cuota de CI; verificáu con un commit de prueba naciu en GitLab qu'apaeció en GitHub). El job `mirror_to_github` de `.gitlab-ci.yml` queda como respaldu.
3. **Antibucle:** enantes d'empujar, cada script fai `git ls-remote` y compara'l SHA; si'l commit yá ta nel destín, **nun fai nada**.
4. **Credenciales:** una clave SSH de despliegue (solo esti repositoriu, con escritura) que'l so llau priváu vive como secretu en GitHub Secrets y como variable *masked* en GitLab CI. Nunca ta nel repositoriu.

Pa probalo: fai un commit vacíu en GitHub (`git commit --allow-empty -m "prueba espeyu"`) y mira GitLab; y al aviesu clonando GitLab. En minutos, l'otru llau lo tendrá.

## Llección 10 — Problemes frecuentes

| Problema | Solución |
|---|---|
| `javac: command not found` | Instala un JDK 17+ (`sudo apt install default-jdk`). |
| `You must install or update .NET to run this application` (ves «8.0.0» pero tienes el 10) | En Linux usa `DOTNET_ROLL_FORWARD=Major ./PaginasAmarillasIndra …` o compila l'exe autónomu de la Llección 8. |
| «Ensin resultancies» buscando algo que esiste | Revisa que tan les 12 columnes; una fila con un `;` de más/o de menos se lle desplazada. |
| Añadí una fila y nun apaez | El `id` debe ser un númberu únicu mayor que l'anterior y la llinia **nun** debe principiar por `#`. |
| `--lang` nun fai nada | Debe dir **enantes** del comandu: `--lang eu buscar …`, nun `buscar … --lang eu`. |

## Llección 11 — Privacidá y bon usu (RGPD)

La base inicial tien **datos corporativos públicos** (teléfonu/web oficiales, corréu públicu del DPO) y files **EJEMPLO** (EXEMPLU).
Enantes d'añadir a una persona real pregúntate:

1. ¿Ye un datu **profesional públicu** (web corporativa) o tengo'l so **consentimientu**?
2. ¿Lo precisa'l to equipu pa trabayar? Si nun, nun lo guardes.
3. Nunca guardes teléfonos/correos **personales privaos**, contraseñes nin datos sensibles.

Sustitúi les files EJEMPLO poles toes persones de referencia reales cuando les conozas.

## ✅ Exercicios finales

1. Llista solo les persones de referencia n'asturianu. *(Pista: `--lang ast listar --solo-referencias`)*
2. Atopa'l contactu del DPO ensin escribir nenguna tilde y abre la so ficha.
3. Añade una persona de referencia inventada en Vitoria y atópala con dos filtros a la vez.
4. Executu `./tests/probar.sh` y confirma «30 superaes, 0 fallaes».
5. (Windows) Repite l'exerciciu 1 con `buscar.cmd`.

> Siguiente pasu suxeríu: llei'l [README](README.ast.md) y prueba la manera interactiva ensin argumentos. ¡Buena busca! 📒
