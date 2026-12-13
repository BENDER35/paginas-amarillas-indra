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

---

## Lege-oharra

- **Izaki ez-ofiziala:** Proiektu hau herritarren ekimen informatiboa da, eta ez du loturarik datuak biltzen diren administrazio, erakunde edo enpresarekin. Ez da arreta edo tramiteetarako bide ofizial bat.
- **Egiazintasuna eta eguneratzea:** Datuak iturri publiko eta ofizialetatik datoz, hala adierazita dagoenean, baina akatsak izan ditzakete edo eguneratu gabe gelditu daitezke aurretiko abisurik gabe. Egiaztatu informazioa beti iturri ofizialean, erabilera ofizial edo garrantzitsuren aurretik.
- **Datu pertsonalak:** Harremanetarako datu publikoak bakarrik sartzen dira (kargu publikoak, zentralitako eta zerbitzuetako telefonoak, eta erakunde-webguneak). Kaltetutako pertsona bazara eta zure datuen zuzenketa, eguneratzea edo ezabatzea eskatu nahi baduzu, ireki *issue* bat biltegi honetan edo jarri harremanetan proiektuaren titularrarekin. Tratamendua (EB) 2016/679 Erregelamenduaren (DBEO/GDPR) eta 3/2018 Lege Organikoaren (LOPDGDD) arabera egiten da.
- **Jabetza intelektuala eta berrerabilpena:** Kodea `LICENSE` fitxategian adierazitako lizentziaren babesean banatzen da, halakorik badago. Hirugarrenen datuak eta edukiak dagozkien titularrenak dira, eta iturri bakoitzak argitaratutako baldintzak errespetatuz berrerabili behar dira (adibidez, open data baldintzak edo ODbL lizentzia, hala dagokionean).
- **Erantzukizuna:** Egilea ez da informazioaren erabileraz, horretan oinarritutako erabakietatik sortutako kalteez, ezta estekatutako guneetako edukiez ere erantzule egiten. Proiektu hau erabiltzeak lege-oharra onartzea dakar.
- **Larrialdiak eta curriculumak bidaltzea:** Ez erabili direktorio honetako telefonoak, helbide elektronikoak ezta helbideak ere larrialdietarako edo erakunderen edo enpresaren giza baliabideen sailera zure curriculuma bidaltzeko. Larrialdi-kasu batean deitu 112 zenbakira edo jarri harremanetan zuzenean dagokion zerbitzu ofizialarekin, eta zure curriculuma bidaltzeko erabili erakunde edo enpresa bakoitzaren lan-kanal ofizialak bakarrik. Proiektu hau informazio-direktorio bat baino ez da, eta ez da arreta, izapide edo langileen hautaketarako bide ofizial bat.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
