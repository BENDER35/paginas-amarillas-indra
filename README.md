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

<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`buscar.sh`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/paginas-amarillas-indra.cmd` / `windows/paginas-amarillas-indra.ps1`, o el proyecto .NET: `windows-dotnet/PaginasAmarillasIndra.csproj` | `powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-indra.ps1 --list` · `windows\paginas-amarillas-indra.cmd` |
| Android (APK) | `android/paginas-amarillas-indra.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/paginas-amarillas-indra.sh` | `bash termux/paginas-amarillas-indra.sh --install` · `bash termux/paginas-amarillas-indra.sh --list` · `bash termux/paginas-amarillas-indra.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/paginas-amarillas-indra · GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-indra
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->
