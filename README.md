# 📒 Páginas Amarillas de Indra

> **Busca los datos de contacto y las personas de referencia de Indra.**
> Dos versiones con la misma lógica y los mismos datos:
> **Windows (.NET 8)** y **Linux (Java 17+)** · Interfaz en **español, inglés, euskera y asturiano (bable)**

[![Linux/Java](https://img.shields.io/badge/Linux-Java%2017%2B-orange)](#-versión-linux-java)
[![Windows/.NET](https://img.shields.io/badge/Windows-.NET%208-blue)](#-versión-windows-net)
[![Espejo](https://img.shields.io/badge/GitHub_%3C-%3E_GitLab-espejo_bidireccional-green)](#-espejo-bidireccional-github--gitlab)

---

## 📖 Documentación en 4 idiomas / Documentation in 4 languages / 4 hizkuntzetan / En 4 llinguas

| Idioma | README | Guía didáctica |
|---|---|---|
| 🇪🇸 Español | [docs/README.es.md](docs/README.es.md) | [docs/GUIA.es.md](docs/GUIA.es.md) |
| 🇬🇧 English | [docs/README.en.md](docs/README.en.md) | [docs/GUIA.en.md](docs/GUIA.en.md) |
| 🇪🇺 Euskara | [docs/README.eu.md](docs/README.eu.md) | [docs/GUIA.eu.md](docs/GUIA.eu.md) |
| 🇦🇸 Asturianu (bable) | [docs/README.ast.md](docs/README.ast.md) | [docs/GUIA.ast.md](docs/GUIA.ast.md) |

---

## 🚀 Uso rápido

**Linux (Java):**

```bash
./linux-java/build.sh          # compila -> linux-java/paginas-amarillas-indra.jar
./buscar.sh listar             # lista todos los contactos
./buscar.sh buscar minsait     # busca por texto libre (sin importar acentos/mayúsculas)
./buscar.sh detalle 1          # ficha completa del contacto nº 1
./buscar.sh --lang eu listar --solo-referencias   # solo personas de referencia, en euskera
```

**Windows (.NET):**

```bat
windows-dotnet\compilar.bat    :: compila -> windows-dotnet\publish\PaginasAmarillasIndra.exe
buscar.cmd buscar alcobendas
buscar.cmd --lang ast detalle 4
buscar.cmd                      :: sin argumentos: modo interactivo
```

**Añadir una persona de referencia** (se guarda en `datos/contactos.csv`):

```bash
./buscar.sh anadir --nombre "Ada Ejemplo" --cargo "Jefa de proyecto" \
  --departamento Minsait --ciudad Vitoria --referencia si --notas "Persona de referencia del equipo X"
```

**Comprobar que todo funciona:** `./tests/probar.sh` (Linux) · `tests\probar.cmd` (Windows)

---

## 🗂 Estructura del proyecto

```
paginas-amarillas-indra/
├── buscar.sh / buscar.cmd     # lanzadores rápidos (Linux / Windows)
├── datos/contactos.csv        # ⭐ base de datos de contactos (editable, ';', UTF-8)
├── linux-java/                # versión Linux en Java (sin dependencias)
│   ├── build.sh  run.sh  pom.xml
│   └── src/main/java/es/indra/paginasamarillas/Main.java
├── windows-dotnet/            # versión Windows en .NET 8 (sin paquetes NuGet)
│   ├── PaginasAmarillasIndra.csproj
│   ├── Program.cs  compilar.bat  buscar.cmd
├── tests/probar.sh|probar.cmd # pruebas automáticas de ambas versiones
├── scripts/mirror/            # guion de espejo bidireccional GitHub <-> GitLab
└── docs/                      # README y guía didáctica en es / en / eu / ast
```

## 🐧 Versión Linux (Java)

- **Requisitos:** JDK 17+ (`sudo apt install default-jdk` en Debian/Ubuntu).
- **Compilar:** `./linux-java/build.sh` (o `mvn package` si prefieres Maven).
- **Ejecutar:** `java -jar linux-java/paginas-amarillas-indra.jar <comando>` o `./buscar.sh`.

## 🪟 Versión Windows (.NET)

- **Requisitos:** SDK de .NET 8 o superior ([dotnet.microsoft.com/download](https://dotnet.microsoft.com/download)).
- **Compilar:** `windows-dotnet\compilar.bat` → `windows-dotnet\publish\PaginasAmarillasIndra.exe`.
- **Ejecutar:** `buscar.cmd <comando>` (también `dotnet run --project windows-dotnet`).

## 🔁 Espejo bidireccional GitHub ↔ GitLab

Este repositorio se mantiene sincronizado automáticamente en ambos sentidos:

- **GitHub → GitLab:** espejo *pull* configurado en el proyecto de GitLab + workflow de GitHub Actions (`.github/workflows/mirror-to-gitlab.yml`), verificado automáticamente.
- **GitLab → GitHub:** *push mirror* nativo de GitLab (remote mirror por SSH, sin consumir cuota CI) + job `mirror_to_github` de `.gitlab-ci.yml` como respaldo.
- **Antibucle:** los workflows comprueban si el commit ya existe en el destino (`ls-remote` por SHA) y se detienen si es así; los espejos nativos son inherentemente idempotentes.
- **Claves SSH de despliegue** (solo este repo, con escritura): una para los workflows (secreto en GitHub / variable masked en GitLab) y la pública generada por GitLab para su push mirror, registrada en GitHub. Ver [docs/GUIA.es.md §9](docs/GUIA.es.md).

## 🔒 Privacidad (importante)

La base inicial contiene **datos corporativos públicos** (sede, web y teléfono oficiales de indracompany.com, email público del DPO) y **filas EJEMPLO** editables.
Añade solo datos profesionales **públicos o con consentimiento** de la persona. Nunca datos personales privados (RGPD / LOPDGDD). Detalle en la guía didáctica.

## 📄 Licencia

Uso libre para fines internos y educativos. Indra, Minsait e IndraMind son marcas de sus respectivos propietarios; este proyecto no está afiliado a Indra.

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Qué incluye (cuando aplica)
- `*-lowres-linux-x86_64.zip` / `.tar.gz`: paquete portable para Linux (incluye scripts `.py`/`.sh`, `.jar` Java si existe, y datos). Funciona en PCs antiguos con Linux 32/64-bit y pocos recursos.
- `*_lowres_amd64.deb`: paquete Debian/Ubuntu (amd64) que instala el contenido en `/opt/<app>/` y un lanzador en `/usr/local/bin/`.
- Para repos con Java: se incluye JAR ejecutable (`java -jar ...`) compatible con JRE 8+ (apto para equipos antiguos).
- Para repos con Python: script ejecutable con Python 3 (sin dependencias pesadas).
- Para repos con .NET: se incluye código fuente y se recomienda la build framework-dependent para bajo consumo; binarios self-contained solo en arquitecturas soportadas.

### Recomendaciones para equipos antiguos / bajos recursos
- Linux: usar el `.deb` o el `.tar.gz` portable. Preferir el JAR/script (mínimo consumo de RAM).
- Windows antiguo: usar el `.jar` con JRE 8+ o el `.exe` si se incluye.
- Evitar ejecutar varias búsquedas en paralelo; usar `--help` para opciones de límite.
- No requiere GPU ni servicios en segundo plano.
