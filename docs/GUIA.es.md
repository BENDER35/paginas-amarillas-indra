# 🎓 Guía didáctica — Páginas Amarillas de Indra (Español)

Una guía paso a paso para aprender el programa **haciendo**: cada lección termina con un ejercicio.
No necesitas saber programar para usarlo; si quieres ir más allá, la Lección 8 explica cómo recompilar el código.

**Índice:** 1 Qué es · 2 Requisitos · 3 Primera ejecución · 4 Buscar · 5 Filtrar y ver detalles · 6 Añadir contactos · 7 Idiomas · 8 Compilar desde el código · 9 Espejo GitHub↔GitLab · 10 Problemas frecuentes · 11 Privacidad · Ejercicios finales

---

## Lección 1 — Qué es este programa

Imagina una **agenda telefónica de empresa** (`datos/contactos.csv`) con dos «buscadores» que leen esa misma agenda:

- 🐧 **Linux/Java** (`linux-java/`) — el «buscador» para Linux.
- 🪟 **Windows/.NET** (`windows-dotnet/`) — el «buscador» para Windows.

Ambos hacen exactamente lo mismo: si aprendes uno, sabes usar el otro. La agenda es un fichero de texto (CSV) que puedes abrir con cualquier editor o con Excel/LibreOffice Calc.

## Lección 2 — Requisitos

| Sistema | Necesitas | Comando típico de instalación |
|---|---|---|
| Linux | Java 17 o superior | `sudo apt install default-jdk` (Debian/Ubuntu) |
| Windows | .NET SDK 8 o superior | Descárgalo de <https://dotnet.microsoft.com/download> |

Comprueba tu instalación: `java -version` (en Linux) o `dotnet --info` (en Windows).

## Lección 3 — Primera ejecución

```bash
./linux-java/build.sh     # Linux: compila el .jar (solo la primera vez)
./buscar.sh listar        # lista toda la agenda
```
```bat
windows-dotnet\compilar.bat
buscar.cmd listar
```

Verás una línea por contacto: `id | nombre | departamento | ciudad`. Las personas de referencia llevan la marca `[persona de referencia]`.

> 💡 **Truco:** si ejecutas `./buscar.sh` **sin argumentos**, entras en *modo interactivo*: escribe comandos y `salir` para terminar. Ideal para practicar sin acordarte de la sintaxis.

## Lección 4 — Buscar

```bash
./buscar.sh buscar minsait          # por nombre, cargo, departamento, ciudad…
./buscar.sh buscar proteccion       # SIN tilde también funciona («protección»)
./buscar.sh buscar ALCOBENDAS       # las MAYÚSCULAS no importan
./buscar.sh buscar defensa madrid   # varias palabras = todas deben coincidir
./buscar.sh buscar zzznada          # «Sin resultados…» y código de salida 1
```

La búsqueda **normaliza** el texto (minúsculas, sin acentos) en ambos programas, por eso `proteccion`, `Protección` y `PROTECCIÓN` encuentran lo mismo.

## Lección 5 — Filtrar, listar y ver el detalle

```bash
./buscar.sh listar --solo-referencias                 # solo personas de referencia
./buscar.sh buscar ejemplo --departamento minsait     # texto + filtro por departamento
./buscar.sh listar --ciudad Vitoria                   # filtro por ciudad
./buscar.sh detalle 4                                 # ficha completa del nº 4 (DPO)
```

El `detalle` muestra todos los campos no vacíos. Observa que el contacto 1 tiene el teléfono público oficial `+34 914 805 002` publicado en indracompany.com.

## Lección 6 — Añadir contactos y personas de referencia

Forma rápida (recomendada):

```bash
./buscar.sh anadir --nombre "Ada Ejemplo" --cargo "Jefa de proyecto" \
  --departamento Minsait --ciudad Vitoria --pais España \
  --telefono "+34 910 000 000" --email "ada@indra.es" --referencia si \
  --notas "Persona de referencia del equipo X"
```

Forma manual: abre `datos/contactos.csv`, añade una fila con **12 campos separados por `;`** y guarda en UTF-8:

```
13;Ada Ejemplo;Jefa de proyecto;Minsait;Oficina Central;Vitoria;España;+34 910 000 000;ada@indra.es;;s;Persona de referencia del equipo X
```

⚠️ **Nunca uses `;` dentro de un campo** (por ejemplo en las notas): rompería el número de columnas. Usa comas o «y».
Si no encuentras un CSV, el programa usa datos integrados de ejemplo y al añadir crea `datos/contactos.csv` automáticamente.

## Lección 7 — Idiomas de la interfaz

```bash
./buscar.sh --lang es buscar minsait   # español (por defecto)
./buscar.sh --lang en buscar minsait   # English
./buscar.sh --lang eu buscar minsait   # euskera
./buscar.sh --lang ast buscar minsait  # asturianu / bable
```

La opción `--lang` va **siempre antes** del comando. Los nombres de los comandos y filtros (`buscar`, `listar`, `--solo-referencias`…) son los mismos en los 4 idiomas para no tener que aprender dos sintaxis.

## Lección 8 — Compilar desde el código (para curiosos)

- **Java:** `./linux-java/build.sh` usa `javac`+`jar` (sin descargar nada). Si tienes Maven: `cd linux-java && mvn package`.
- **.NET:** `dotnet publish windows-dotnet -c Release` (o `windows-dotnet\compilar.bat`). En Linux también puedes generar el `.exe` de Windows:
  `dotnet publish windows-dotnet -r win-x64 -c Release --self-contained true -o publish-win` (exe autónomo, sin instalar .NET en el destino).
- **Datos externos:** `--data otra/ruta.csv` o la variable `PAGINAS_AMARILLAS_DATOS=/ruta/contactos.csv`.

## Lección 9 — Espejo bidireccional GitHub ↔ GitLab (cómo funciona)

Este proyecto vive en dos sitios a la vez y se sincroniza solo:

1. **GitHub → GitLab:** GitLab tiene un *pull mirror* desde GitHub; además, el workflow `.github/workflows/mirror-to-gitlab.yml` empuja cada commit de `main` a GitLab (verificado: el workflow terminó en éxito y GitLab recibió el commit).
2. **GitLab → GitHub:** GitLab tiene un *push mirror* nativo por SSH hacia GitHub (no consume cuota de CI; verificado con un commit de prueba nacido en GitLab que apareció en GitHub). Como respaldo queda el job `mirror_to_github` de `.gitlab-ci.yml`.
3. **Antibucle:** antes de empujar, cada workflow hace `git ls-remote` y compara el SHA; si el commit ya está en el destino, **no hace nada**. En los espejos nativos, re-empujar un commit ya presente es un no-op.
4. **Credenciales:** claves SSH de despliegue (solo este repositorio, con escritura): la de los workflows (lado privado como secreto en GitHub Secrets y variable *masked* en base64 en GitLab CI) y la clave pública que GitLab generó para su push mirror, registrada como deploy key en GitHub. Ninguna clave privada está en el repositorio.

Para probarlo: haz un commit vacío en GitHub (`git commit --allow-empty -m "prueba espejo"`) y mira GitLab; y viceversa clonando GitLab. En minutos, el otro lado lo tendrá.

## Lección 10 — Problemas frecuentes

| Problema | Solución |
|---|---|
| `javac: command not found` | Instala un JDK 17+ (`sudo apt install default-jdk`). |
| `You must install or update .NET to run this application` (verás «8.0.0» pero tienes el 10) | En Linux usa `DOTNET_ROLL_FORWARD=Major ./PaginasAmarillasIndra …` o compila el exe autónomo de la Lección 8. |
| «Sin resultados» buscando algo que existe | Revisa que están las 12 columnas; una fila con un `;` de más/o de menos se lee desplazada. |
| Añadí una fila y no aparece | El `id` debe ser un número único mayor que el anterior y la línea **no** debe empezar por `#`. |
| `--lang` no hace nada | Debe ir **antes** del comando: `--lang eu buscar …`, no `buscar … --lang eu`. |

## Lección 11 — Privacidad y buen uso (RGPD)

La base inicial trae datos **corporativos públicos** (teléfono/web oficiales, email público del DPO) y filas **EJEMPLO**.
Antes de añadir a una persona real pregúntate:

1. ¿Es un dato **profesional público** (web corporativa) o tengo su **consentimiento**?
2. ¿Lo necesita tu equipo para trabajar? Si no, no lo guardes.
3. Nunca guardes teléfonos/correos **personales privados**, contraseñas ni datos sensibles.

Sustituye las filas EJEMPLO por tus personas de referencia reales cuando las conozcas.

## ✅ Ejercicios finales

1. Lista solo las personas de referencia en asturiano. *(Pista: `--lang ast listar --solo-referencias`)*
2. Encuentra el contacto del DPO sin escribir ninguna tilde y abre su ficha.
3. Añade a una persona de referencia inventada en Vitoria y encuéntrala con dos filtros a la vez.
4. Ejecuta `./tests/probar.sh` y confirma «30 superadas, 0 fallidas».
5. (Windows) Repite el ejercicio 1 con `buscar.cmd`.

> Siguiente paso sugerido: lee el [README](README.es.md) y prueba el modo interactivo sin argumentos. ¡Buena búsqueda! 📒
