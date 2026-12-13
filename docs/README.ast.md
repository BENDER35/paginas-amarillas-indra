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

---

## Avisu llegal

- **Carácter non oficial:** Esti proyeutu ye una iniciativa ciudadana ya informativa, ensin vinculación cola alministración, organismu o empresa de la que se recueyen los datos. Nun ye un canal oficial d'atención nin de tramitación.
- **Veracidá y actualización:** Los datos vienen de fontes públiques y oficiales cuando asina s'indica, pero pueden contener fallos o quedar desactualizaos ensin preavisu. Verifica siempre la información na fonte oficial enantes de cualquier usu oficial o relevante.
- **Datos personales:** Solo s'inclúin datos de contautu públicos (cargos, teléfonos de centralina/servicios y webs institucionales). Si yes una persona afeutada y quies solicitar la correición, actualización o eliminación de los tos datos, abre un *issue* nesti repositoriu o contauta cola persona titular del proyeutu. El tratamientu realízase conforme al Reglamentu (UE) 2016/679 (RGPD) y la Llei Orgánica 3/2018 (LOPDGDD).
- **Propiedá intelectual y reutilización:** El códigu distribúise baxo la llicencia indicada en `LICENSE`, si esiste. Los datos y conteníos de terceros pertenecen a los sos correspondientes titulares y tienen que reutilizase respetando les condiciones publicaes por cada fonte (por exemplu, términos d'*open data* o llicencia ODbL cuando proceda).
- **Responsabilidá:** La persona autora nun responde del usu que se faiga de la información nin de los daños derivaos de decisiones tomaes basándose nella, nin de los conteníos de los sitios enllazaos. L'usu d'esti proyeutu implica aceptar esti avisu.
- **Emerxencies y unviu de currículums:** Nun uses los teléfonos, correos electrónicos nin direiciones d'esti direutoriu pa casos d'emerxencia nin pa unviar el tos currículum al departamentu de recursos humanos de nengún organismu nin empresa. Nuna emerxencia llama al 112 o contauta direutamente col serviciu oficial correspondiente, y pa unviar el tos currículum usa namái los canales oficiales d'emplegu de cada organismu o empresa. Esti proyeutu ye namái un direutoriu informativu y nun ye un canal oficial d'atención, tramitación nin selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
