# 📒 Indra Yellow Pages — README (English)

Search Indra's **contact details** and **reference people** from the terminal,
on **Windows (.NET 8)** and **Linux (Java 17+)**, with the interface in
**Spanish, English, Basque (Euskara) and Asturian (Bable)**.

## ⚡ Quick start

```bash
# Linux (Java)
./linux-java/build.sh
./buscar.sh listar            # list every contact
./buscar.sh buscar minsait    # free-text search
./buscar.sh detalle 1         # full record #1

# Windows (.NET) — in CMD or PowerShell
windows-dotnet\compilar.bat
buscar.cmd buscar alcobendas
buscar.cmd                    # no arguments: interactive mode
```

## 🔎 Commands

| Command | Example | What it does |
|---|---|---|
| `buscar <text…>` | `buscar defensa madrid` | Searches free text in **all** fields. Case and accents do not matter (`proteccion` finds “Protección”). |
| `listar` | `listar --solo-referencias` | Lists contacts (optional filters). |
| `detalle <id>` | `detalle 4` | Full record: phone, email, web, office, notes… |
| `anadir …` | see below | Adds a new contact to the CSV. |
| `ayuda` | `ayuda` | Shows help in the selected language. |

**Global options** (before the command): `--lang es|en|eu|ast`, `--data <csv path>`.
**Filters** (on `buscar`/`listar`): `--departamento X`, `--ciudad Y`, `--solo-referencias`.

## ➕ Adding a reference person

```bash
./buscar.sh anadir --nombre "Ada Example" --cargo "Project manager" \
  --departamento Minsait --ciudad Vitoria --pais España \
  --telefono "+34 910 000 000" --email "ada@indra.es" \
  --referencia si --notas "Team X reference person"
```

It is appended to `datos/contactos.csv` with the next free `id`.

## 🗄 Data format (`datos/contactos.csv`)

UTF-8, separator `;`, exactly 12 columns per row:
`id;nombre;cargo;departamento;sede;ciudad;pais;telefono;email;web;es_referencia;notas`

- Lines starting with `#` are comments (they document the format).
- `es_referencia`: `s` = habitual reference person · `n` = general contact.
- ⚠️ **Never use `;` inside a field** (it would break the columns).
- If the CSV cannot be found, a **built-in sample seed** is used instead.

## 🌐 Languages

`--lang es` (Español) · `--lang en` (English) · `--lang eu` (Euskera) · `--lang ast` (Asturianu/Bable).
Example: `./buscar.sh --lang eu buscar minsait`

## 🧪 Tests

```bash
./tests/probar.sh     # Linux: builds Java + .NET and runs 30 checks
tests\probar.cmd      # Windows: .NET checks
```

## 🔒 Privacy

The initial database contains **public corporate data** (official website/contact phone, public DPO email)
and rows marked **EJEMPLO** (EXAMPLE) for you to replace. Only add public professional data or data with consent (GDPR).
Full guide: [docs/GUIA.en.md](GUIA.en.md) · Other languages: [Español](README.es.md) · [Euskara](README.eu.md) · [Asturianu](README.ast.md)
