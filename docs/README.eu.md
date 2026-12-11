# 📒 INDRAren Orri HoriaK — README (Euskara)

Bilatu **INDRAren harremanetarako datuak** eta **erreferentziazko pertsonak** terminaletik,
**Windows (.NET 8)** eta **Linux (Java 17+)** sistemetan, interfazea **gazteleraz, ingelesez, euskaraz eta asturieraz (bable)**.

## ⚡ Hasiera azkarra

```bash
# Linux (Java)
./linux-java/build.sh
./buscar.sh listar            # harreman guztiak erakusten ditu
./buscar.sh buscar minsait    # testu libreko bilaketa
./buscar.sh detalle 1         # 1. harremanaren fitxa osoa

# Windows (.NET) — CMD edo PowerShell-en
windows-dotnet\compilar.bat
buscar.cmd buscar alcobendas
buscar.cmd                    # argumenturik gabe: elkarrekintza modua
```

## 🔎 Aginduak

| Agindua | Adibidea | Zer egiten du |
|---|---|---|
| `buscar <testua…>` | `buscar defensa madrid` | Testu librean bilatzen du **eremu guztietan**. Maiuskulak eta azentuek ez dute axola (`proteccion` → «Protección»). |
| `listar` | `listar --solo-referencias` | Harremanak zerrendatzen ditu (aukerako iragazkiak). |
| `detalle <id>` | `detalle 4` | Fitxa osoa: telefonoa, posta elektronikoa, webgunea, egoitza, oharrak… |
| `anadir …` | behean ikusi | Harreman berria CSVra gehitzen du. |
| `ayuda` | `ayuda` | Aukeratutako hizkuntzako laguntza erakusten du. |

**Aukera orokorrak** (aginduaren aurretik): `--lang es|en|eu|ast`, `--data <csv bidea>`.
**Iragazkiak** (`buscar`/`listar`-en): `--departamento X`, `--ciudad Y`, `--solo-referencias`.

## ➕ Erreferentziazko pertsona bat gehitzea

```bash
./buscar.sh anadir --nombre "Ada Adibidea" --cargo "Proiektuburua" \
  --departamento Minsait --ciudad Vitoria --pais España \
  --telefono "+34 910 000 000" --email "ada@indra.es" \
  --referencia si --notas "X taldeko erreferentziazko pertsona"
```

`datos/contactos.csv`-ra gehitzen da, hurrengo `id` librearekin.

## 🗄 Datu-formatua (`datos/contactos.csv`)

UTF-8, bereizlea `;`, lerro bakoitzean 12 zutabe zehatz:
`id;nombre;cargo;departamento;sede;ciudad;pais;telefono;email;web;es_referencia;notas`

- `#` batekin hasten diren lerroak iruzkinak dira (formatua azaltzen dute).
- `es_referencia`: `s` = ohiko erreferentziazko pertsona · `n` = harreman orokorra.
- ⚠️ **Ez erabili `;` eremu baten barruan** (zutabeak apurtuko lituzke).
- CSV ez bada aurkitzen, programak **barneko adibide-hazia** erabiltzen du.

## 🌐 Hizkuntzak

`--lang es` (Gaztelera) · `--lang en` (Ingelesa) · `--lang eu` (Euskara) · `--lang ast` (Asturiera/Bable).
Adibidea: `./buscar.sh --lang eu buscar minsait`

## 🧪 Probak

```bash
./tests/probar.sh     # Linux: Java + .NET konpilatu eta 30 egiaztapen egin
tests\probar.cmd      # Windows: .NET egiaztapenak
```

## 🔒 Pribatutasuna

Hasierako datu-baseak **harreman publiko korporatiboak** (webgune/telefono ofizialak, DPOren posta publikoa)
eta ordezkatu beharreko **EJEMPLO (ADIBIDE)** lerroak ditu. Gehitu soilik datu profesional publikoak edo baimena dutenak (RGPD).
Gida osoa: [docs/GUIA.eu.md](GUIA.eu.md) · Beste hizkuntzak: [Gaztelera](README.es.md) · [Ingelesa](README.en.md) · [Asturiera](README.ast.md)
