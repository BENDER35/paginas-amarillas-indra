# 📒 Páxines Amarilles d'Indra — README (Asturianu / Bable)

Busca los **datos de contactu** y les **persones de referencia d'Indra** dende la terminal,
en **Windows (.NET 8)** y en **Linux (Java 17+)**, cola interfaz en **español, inglés, euskera y asturianu (bable)**.

## ⚡ Entamu rápidu

```bash
# Linux (Java)
./linux-java/build.sh
./buscar.sh listar            # amuesa tolos contactos
./buscar.sh buscar minsait    # busca por testu llibre
./buscar.sh detalle 1         # ficha completa del contactu nᵘ 1

# Windows (.NET) — en CMD o PowerShell
windows-dotnet\compilar.bat
buscar.cmd buscar alcobendas
buscar.cmd                    # ensin argumentos: manera interactiva
```

## 🔎 Comandos

| Comandu | Exemplu | Qué fai |
|---|---|---|
| `buscar <testu…>` | `buscar defensa madrid` | Busca por testu llibre en **tolos campos**. Nun importen les mayúscules nin les tildes (`proteccion` atopa «Protección»). |
| `listar` | `listar --solo-referencias` | Llista los contactos (filtros opcionales). |
| `detalle <id>` | `detalle 4` | Ficha completa: teléfonu, corréu, web, sede, notes… |
| `anadir …` | embaxo | Añade un contactu nuevu al CSV. |
| `ayuda` | `ayuda` | Amuesa l'ayúda na llingua escoyida. |

**Opciones globales** (enantes del comandu): `--lang es|en|eu|ast`, `--data <ruta.csv>`.
**Filtros** (en `buscar`/`listar`): `--departamento X`, `--ciudad Y`, `--solo-referencias`.

## ➕ Añadir una persona de referencia

```bash
./buscar.sh anadir --nombre "Ada Exemplu" --cargo "Xefa de proyeutu" \
  --departamento Minsait --ciudad Vitoria --pais España \
  --telefono "+34 910 000 000" --email "ada@indra.es" \
  --referencia si --notas "Persona de referencia del equipu X"
```

Guárdase como fila nueva en `datos/contactos.csv` col siguiente `id` llibre.

## 🗄 Formatu de datos (`datos/contactos.csv`)

UTF-8, separador `;`, 12 columnes exactes per fila:
`id;nombre;cargo;departamento;sede;ciudad;pais;telefono;email;web;es_referencia;notas`

- Les llinies que principien por `#` son comentarios (espliquen el formatu).
- `es_referencia`: `s` = persona de referencia habitual · `n` = contactu xeneral.
- ⚠️ **Nun uses `;` dientro d'un campu** (arroturía les columnes).
- Si'l CSV nun s'atopa, el programa usa una **grana integrada** d'exemplu.

## 🌐 Llingües

`--lang es` (Español) · `--lang en` (English) · `--lang eu` (Euskera) · `--lang ast` (Asturianu/Bable).
Exemplu: `./buscar.sh --lang eu buscar minsait`

## 🧪 Pruebes

```bash
./tests/probar.sh     # Linux: compila Java y .NET y fai 30 comprobaciones
tests\probar.cmd      # Windows: pruebes de la versión .NET
```

## 🔒 Privacidá

La base inicial tien **datos corporativos públicos** (web/teléfonu de contactu oficiales, corréu públicu del DPO)
y files marcaes **EJEMPLO** (EXEMPLU) pa sustituyir. Añade solu datos profesionales públicos o con consentimientu (RGPD).
Guía completa: [docs/GUIA.ast.md](GUIA.ast.md) · Otres llingües: [Español](README.es.md) · [English](README.en.md) · [Euskera](README.eu.md)
