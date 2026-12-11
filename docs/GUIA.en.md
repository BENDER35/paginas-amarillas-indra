# 🎓 Didactic guide — Indra Yellow Pages (English)

A step-by-step guide to learn the program **by doing**: every lesson ends with an exercise.
You do not need to be a programmer to use it; Lesson 8 shows how to rebuild it from source.

**Contents:** 1 What it is · 2 Requirements · 3 First run · 4 Searching · 5 Filtering & details · 6 Adding contacts · 7 Languages · 8 Building from source · 9 GitHub↔GitLab mirror · 10 Troubleshooting · 11 Privacy · Final exercises

---

## Lesson 1 — What this program is

Imagine a **company phone book** (`datos/contactos.csv`) with two “searchers” that read that same book:

- 🐧 **Linux/Java** (`linux-java/`) — the searcher for Linux.
- 🪟 **Windows/.NET** (`windows-dotnet/`) — the searcher for Windows.

Both behave identically: learn one and you know the other. The book is a plain-text CSV file you can open in any editor or in Excel/LibreOffice Calc.

## Lesson 2 — Requirements

| System | You need | Typical install command |
|---|---|---|
| Linux | Java 17 or newer | `sudo apt install default-jdk` (Debian/Ubuntu) |
| Windows | .NET SDK 8 or newer | Download from <https://dotnet.microsoft.com/download> |

Check your setup: `java -version` (Linux) or `dotnet --info` (Windows).

## Lesson 3 — First run

```bash
./linux-java/build.sh     # Linux: builds the .jar (first time only)
./buscar.sh listar        # lists the whole phone book
```
```bat
windows-dotnet\compilar.bat
buscar.cmd listar
```

You will see one line per contact: `id | name | department | city`. Reference people carry the `[reference person]` tag translated to your language.

> 💡 **Tip:** run `./buscar.sh` with **no arguments** to enter *interactive mode*: type commands and `salir` to quit. Perfect for practising.

## Lesson 4 — Searching

```bash
./buscar.sh buscar minsait          # by name, role, department, city…
./buscar.sh buscar proteccion       # WITHOUT the accent also works (“protección”)
./buscar.sh buscar ALCOBENDAS       # UPPERCASE does not matter
./buscar.sh buscar defensa madrid   # several words = all of them must match
./buscar.sh buscar zzznada          # “No results…” and exit code 1
```

Search **normalises** text (lowercase, no accents) in both programs, so `proteccion`, `Protección` and `PROTECCIÓN` all find the same record.

## Lesson 5 — Filtering, listing and details

```bash
./buscar.sh listar --solo-referencias                 # reference people only
./buscar.sh buscar ejemplo --departamento minsait     # text + department filter
./buscar.sh listar --ciudad Vitoria                   # city filter
./buscar.sh detalle 4                                 # full record #4 (DPO)
```

`detalle` shows every non-empty field. Note record 1 carries the official public phone `+34 914 805 002` published on indracompany.com.

## Lesson 6 — Adding contacts and reference people

Quick way (recommended):

```bash
./buscar.sh anadir --nombre "Ada Example" --cargo "Project manager" \
  --departamento Minsait --ciudad Vitoria --pais España \
  --telefono "+34 910 000 000" --email "ada@indra.es" --referencia si \
  --notas "Team X reference person"
```

Manual way: open `datos/contactos.csv`, add a row with **12 fields separated by `;`** and save as UTF-8:

```
13;Ada Example;Project manager;Minsait;Central Office;Vitoria;Spain;+34 910 000 000;ada@indra.es;;s;Team X reference person
```

⚠️ **Never use `;` inside a field** (e.g. in the notes): it would shift the columns. Use commas or “and”.
If no CSV is found, built-in sample data is used and adding a contact creates `datos/contactos.csv` automatically.

## Lesson 7 — Interface languages

```bash
./buscar.sh --lang es buscar minsait   # Spanish (default)
./buscar.sh --lang en buscar minsait   # English
./buscar.sh --lang eu buscar minsait   # Basque (Euskara)
./buscar.sh --lang ast buscar minsait  # Asturian (Bable)
```

`--lang` always goes **before** the command. Command and filter names (`buscar`, `listar`, `--solo-referencias`…) stay the same in all four languages so you only learn one syntax.

## Lesson 8 — Building from source (for the curious)

- **Java:** `./linux-java/build.sh` uses `javac`+`jar` (downloads nothing). With Maven: `cd linux-java && mvn package`.
- **.NET:** `dotnet publish windows-dotnet -c Release` (or `windows-dotnet\compilar.bat`). From Linux you can also build a standalone Windows `.exe`:
  `dotnet publish windows-dotnet -r win-x64 -c Release --self-contained true -o publish-win` (no .NET install needed on the target).
- **External data:** `--data path/to.csv` or the env var `PAGINAS_AMARILLAS_DATOS=/path/contacts.csv`.

## Lesson 9 — Bidirectional GitHub ↔ GitLab mirror (how it works)

This project lives in two places at once and synchronises itself:

1. **GitHub → GitLab:** GitLab has a *pull mirror* from GitHub; additionally the workflow `.github/workflows/mirror-to-gitlab.yml` pushes every `main` commit to GitLab (verified: the workflow succeeded and GitLab received the commit).
2. **GitLab → GitHub:** GitLab has a native SSH *push mirror* to GitHub (it does not consume CI quota; verified with a test commit born on GitLab that appeared on GitHub). The `mirror_to_github` job in `.gitlab-ci.yml` remains as a backup.
3. **Anti-loop:** before pushing, each workflow runs `git ls-remote` and compares the SHA; if the commit already exists at the destination it **does nothing**. With native mirrors, re-pushing an existing commit is a no-op.
4. **Credentials:** SSH deploy keys (this repository only, read/write): the workflow key (private half as a GitHub secret and as a masked base64 GitLab CI variable) and the public key GitLab generated for its push mirror, registered as a deploy key on GitHub. No private key is ever in the repository.

To test it: make an empty commit on GitHub (`git commit --allow-empty -m "mirror test"`) and check GitLab; and vice versa by cloning GitLab. Within minutes the other side will have it.

## Lesson 10 — Troubleshooting

| Problem | Fix |
|---|---|
| `javac: command not found` | Install JDK 17+ (`sudo apt install default-jdk`). |
| `You must install or update .NET…` (“8.0.0” wanted, you have 10) | On Linux use `DOTNET_ROLL_FORWARD=Major ./PaginasAmarillasIndra …`, or build the self-contained exe from Lesson 8. |
| “No results” for something that exists | Check the 12 columns; a row with one `;` too many/few is read shifted. |
| A row I added does not appear | The `id` must be a unique number and the line must **not** start with `#`. |
| `--lang` seems ignored | It must go **before** the command: `--lang eu buscar …`, not `buscar … --lang eu`. |

## Lesson 11 — Privacy and good practice (GDPR)

The initial database holds **public corporate data** (official phone/web, public DPO email) and **EXAMPLE** rows.
Before adding a real person ask yourself:

1. Is it **public professional data** (corporate web) or do I have their **consent**?
2. Does my team actually need it to work? If not, do not store it.
3. Never store **private personal** phones/emails, passwords or sensitive data.

Replace the EXAMPLE rows with your real reference people when you meet them.

## ✅ Final exercises

1. List only reference people in Asturian. *(Hint: `--lang ast listar --solo-referencias`)*
2. Find the DPO contact without typing any accent and open its record.
3. Add an invented reference person in Vitoria and find them with two filters at once.
4. Run `./tests/probar.sh` and confirm “30 passed, 0 failed”.
5. (Windows) Repeat exercise 1 with `buscar.cmd`.

> Suggested next step: read the [README](README.en.md) and try interactive mode with no arguments. Happy searching! 📒
