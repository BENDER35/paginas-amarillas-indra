# 🎓 Gida didaktikoa — INDRAren Orri Horiak (Euskara)

Urratsez urratseko gida programa **eginez ikasteko**: ikasgai bakoitza ariketa batekin amaitzen da.
Ez duzu programatzailea izan behar erabiltzeko; 8. ikasgaiak kodea nola berreraiki azaltzen du.

**Aurkibidea:** 1 Zer den · 2 Baldintzak · 3 Lehen exekuzioa · 4 Bilatzea · 5 Iragaztea eta xehetasunak · 6 Harremanak gehitzea · 7 Hizkuntzak · 8 Kodea konpilatzea · 9 GitHub↔GitLab ispiluza · 10 Arazo ohikoenak · 11 Pribatutasuna · Azken ariketak

---

## 1. ikasgaia — Zer den programa hau

Imagina ezazu **enpresako telefono-agenda** bat (`datos/contactos.csv`) eta agenda bera irakurtzen duten bi «bilatzaile»:

- 🐧 **Linux/Java** (`linux-java/`) — Linuxerako bilatzailea.
- 🪟 **Windows/.NET** (`windows-dotnet/`) — Windowserako bilatzailea.

Biak berdin jokatzen dira: bat ikasiz gero, bestea ere badakizu. Agenda testu-fitxategi bat da (CSV), edozein editore edo Excel/LibreOffice Calcekin ireki dezakezuna.

## 2. ikasgaia — Baldintzak

| Sistema | Behar duzuna | Instalazio-komando ohikoa |
|---|---|---|
| Linux | Java 17 edo berriagoa | `sudo apt install default-jdk` (Debian/Ubuntu) |
| Windows | .NET SDK 8 edo berriagoa | Deskargatu hemendik: <https://dotnet.microsoft.com/download> |

Egiaztatu instalazioa: `java -version` (Linuxen) edo `dotnet --info` (Windowsen).

## 3. ikasgaia — Lehen exekuzioa

```bash
./linux-java/build.sh     # Linux: .jar-a konpilatzen du (lehen aldiz bakarrik)
./buscar.sh listar        # agenda osoa erakusten du
```
```bat
windows-dotnet\compilar.bat
buscar.cmd listar
```

Harreman bakoitzeko lerro bat ikusiko duzu: `id | izena | saila | hiria`. Erreferentziazko pertsonek `[erreferentziazko pertsona]` etiketa daramate.

> 💡 **Aholku:** `./buscar.sh` **argumenturik gabe** exekutatzen baduzu, *elkarrekintza modura* sartuko zara: idatzi aginduak eta `salir` amaitzeko. Sintaxia gogoratu gabe praktikatzeko aproposa.

## 4. ikasgaia — Bilatzea

```bash
./buscar.sh buscar minsait          # izena, kargua, saila, hiria…
./buscar.sh buscar proteccion       # azenturik GABE ere funtzionatzen du («protección»)
./buscar.sh buscar ALCOBENDAS       # maiuskulek ez dute axola
./buscar.sh buscar defensa madrid   # hitz bat baino gehiago = guztiak bat etorri behar dute
./buscar.sh buscar zzznada          # «Ez dago emaitzarik…» eta 1 irteera-kodea
```

Bilaketak testua **normalizatzen** du (minuskulak, azenturik gabe) bi programetan, horregatik `proteccion`, `Protección` eta `PROTECCIÓN` gauza bera aurkitzen dute.

## 5. ikasgaia — Iragaztea, zerrendatzea eta xehetasuna

```bash
./buscar.sh listar --solo-referencias                 # erreferentziazko pertsonak bakarrik
./buscar.sh buscar ejemplo --departamento minsait     # testua + sailaren iragazkia
./buscar.sh listar --ciudad Vitoria                   # hiriaren iragazkia
./buscar.sh detalle 4                                 # 4.aren fitxa osoa (DPO)
```

`detalle`-k eremu ez-huts guztiak erakusten ditu. Kontuan izan 1. harremanak indracompany.com-en argitaratutako `+34 914 805 002` telefono publiko ofiziala daramala.

## 6. ikasgaia — Harremanak eta erreferentziazko pertsonak gehitzea

Modu azkarra (gomendatua):

```bash
./buscar.sh anadir --nombre "Ada Adibidea" --cargo "Proiektuburua" \
  --departamento Minsait --ciudad Vitoria --pais España \
  --telefono "+34 910 000 000" --email "ada@indra.es" --referencia si \
  --notas "X taldeko erreferentziazko pertsona"
```

Eskuzko modua: ireki `datos/contactos.csv`, gehitu lerro bat **12 eremu `;` bereizita** eta gorde UTF-8an:

```
13;Ada Adibidea;Proiektuburua;Minsait;Bulego Nagusia;Vitoria;España;+34 910 000 000;ada@indra.es;;s;X taldeko erreferentziazko pertsona
```

⚠️ **Ez erabili inoiz `;` eremu baten barruan** (adibidez oharretan): zutabeak mugituko lituzke. Erabili komak edo «eta».
CSVrik aurkitzen ez bada, programak barneko adibide-datuak erabiltzen ditu eta harreman bat gehitzean `datos/contactos.csv` automatikoki sortzen du.

## 7. ikasgaia — Interfazearen hizkuntzak

```bash
./buscar.sh --lang es buscar minsait   # gaztelera (lehenetsia)
./buscar.sh --lang en buscar minsait   # ingelesa
./buscar.sh --lang eu buscar minsait   # euskara
./buscar.sh --lang ast buscar minsait  # asturiera / bable
```

`--lang` **beti aginduaren aurretik** doa. Agindu eta iragazki izenak (`buscar`, `listar`, `--solo-referencias`…) berdinak dira lau hizkuntzetan sintaxi bakarra ikasteko.

## 8. ikasgaia — Kodea konpilatzea (jakin-minduentzat)

- **Java:** `./linux-java/build.sh`-k `javac`+`jar` erabiltzen du (ezer deskargatu gabe). Maven baduzu: `cd linux-java && mvn package`.
- **.NET:** `dotnet publish windows-dotnet -c Release` (edo `windows-dotnet\compilar.bat`). Linuxetik Windowsen `.exe` autonomoa ere sor dezakezu:
  `dotnet publish windows-dotnet -r win-x64 -c Release --self-contained true -o publish-win` (ez du .NET instalaziorik behar helburuan).
- **Kanpoko datuak:** `--data bide/orria.csv` edo `PAGINAS_AMARILLAS_DATOS=/bidea/harremanak.csv` ingurune-aldagaia.

## 9. ikasgaia — GitHub↔GitLab ispilu bidirekzionala (nola funtzionatzen duen)

Proiektu hau bi lekutan bizi da aldi berean eta bere kabuz sinkronizatzen da:

1. **GitHub → GitLab:** GitLabek GitHubetik *pull mirror* dauka; gainera, `.github/workflows/mirror-to-gitlab.yml` lan-fluxuak `main`-eko commit bakoitza GitLabera bidaltzen du.
2. **GitLab → GitHub:** GitLabek SSH bidezko *push mirror* natibo bat du GitHuberantz (ez du CI kuotarik kontsumitzen; GitLaben jaiotako proba-commit batekin egiaztatuta). `.gitlab-ci.yml`-ko `mirror_to_github` lana babeskopia gisa geratzen da.
3. **Begizta-kontrakoa:** bidali aurretik, script bakoitzak `git ls-remote` egiten du eta SHA alderatzen du; commit helburuan badago dagoeneko, **ez du ezer egiten**.
4. **Kredentzialak:** hedatze-gako SSH dedikatu bat (repo hau bakarrik, idazketarekin) zeinaren alde pribatua GitHub Secrets-en eta GitLab CI-ko *masked* aldagai batean bizi den. Ez dago inoiz repoan.

Probatzeko: egin commit huts bat GitHuben (`git commit --allow-empty -m "ispilu proba"`) eta begiratu GitLab; eta alderantziz GitLab klonatuz. Minutu gutxira, beste aldeak izango du.

## 10. ikasgaia — Arazo ohikoenak

| Arazoa | Irtenbidea |
|---|---|
| `javac: command not found` | Instalatu JDK 17+ bat (`sudo apt install default-jdk`). |
| `You must install or update .NET…` («8.0.0» eskatzen du, 10 duzula) | Linuxen erabili `DOTNET_ROLL_FORWARD=Major ./PaginasAmarillasIndra …`, edo egin 8. ikasgaiko exe autonomoa. |
| «Ez dago emaitzarik» dagoen zerbait bilatzean | Egiaztatu 12 zutabeak; `;` bat gehiago/gutxiago duen lerroa mugituta irakurtzen da. |
| Gehitu dudan lerroa ez da agertzen | `id`-ak zenbaki bakar bat izan behar du eta lerroak **ez** du `#`-rekin hasi behar. |
| `--lang`-ek ez du ezer egiten | Aginduaren **aurretik** joan behar du: `--lang eu buscar …`, ez `buscar … --lang eu`. |

## 11. ikasgaia — Pribatutasuna eta erabilera ona (RGPD)

Hasierako datu-baseak **harreman publiko korporatiboak** (telefono/web ofizialak, DPOren posta publikoa) eta **EJEMPLO (ADIBIDE)** lerroak ditu.
Pertsona erreal bat gehitu aurretik galdetu zeure buruari:

1. **Datu profesional publikoa** al da (web korporatiboa) edo haren **baimena** al daukat?
2. Benetan behar al du nire taldeak lanerako? Ez bada, ez gorde.
3. Ez gorde inoiz telefono/posta **pertsonal pribatuak**, pasahitzak edo datu sentikorrak.

Ordezkatu EJEMPLO lerroak zure benetako erreferentziazko pertsonekin haiek ezagutzen dituzunean.

## ✅ Azken ariketak

1. Zerrendatu erreferentziazko pertsonak bakarrik asturieraz. *(Aholkua: `--lang ast listar --solo-referencias`)*
2. Aurkitu DPOren harremana azenturik idatzi gabe eta ireki haren fitxa.
3. Gehitu Vitorian asmatutako erreferentziazko pertsona bat eta aurkitu bi iragazkirekin aldi berean.
4. Exekutatu `./tests/probar.sh` eta berretsi «30 egiaztapen gaindituta, 0 huts».
5. (Windows) Errepikatu 1. ariketa `buscar.cmd`-rekin.

> Hurrengo urrats gomendatua: irakurri [README](README.eu.md) eta probatu argumenturik gabeko elkarrekintza modua. Bilaketa ona! 📒
