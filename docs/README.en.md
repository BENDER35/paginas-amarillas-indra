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

---

## Legal notice

- **Unofficial nature:** This is a citizen, information-only initiative, with no affiliation to the administration, body or company whose data are collected here. It is not an official service or processing channel.
- **Accuracy and updates:** The data come from public, official sources where stated, but may contain errors or become outdated without prior notice. Always verify the information at the official source before any official or relevant use.
- **Personal data:** Only public contact data are included (public offices, switchboard/service phone numbers and institutional websites). If you are an affected person and wish to request correction, updating or deletion of your data, please open an issue in this repository or contact the project owner. Processing complies with Regulation (EU) 2016/679 (GDPR) and Spanish Organic Law 3/2018 (LOPDGDD).
- **Intellectual property and reuse:** The code is distributed under the licence stated in `LICENSE`, if any. Third-party data and content belong to their respective owners and must be reused in accordance with the terms published by each source (for example, open data terms or the ODbL licence where applicable).
- **Liability:** The author is not liable for how the information is used, for damage arising from decisions based on it, or for the content of linked sites. Using this project implies acceptance of this notice.
- **Emergencies and submitting CVs:** Do not use the phone numbers, email addresses or postal addresses in this directory for emergencies or to send your CV to the human resources department of any body or company listed here. In an emergency call 112 or contact the relevant official service directly, and to submit your CV use only the official employment channels of each body or company. This project is only an information directory and is not an official channel for assistance, processing or staff recruitment.

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
