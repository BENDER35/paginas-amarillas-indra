# 📒 Páginas Amarillas de Indra — README (Español)

Busca los **datos de contacto** y las **personas de referencia** de Indra desde la terminal,
en **Windows (.NET 8)** y en **Linux (Java 17+)**, con la interfaz en **español, inglés, euskera y asturiano (bable)**.

## ⚡ Inicio rápido

```bash
# Linux (Java)
./linux-java/build.sh
./buscar.sh listar
./buscar.sh buscar minsait
./buscar.sh detalle 1

# Windows (.NET) — en CMD o PowerShell
windows-dotnet\compilar.bat
buscar.cmd buscar alcobendas
buscar.cmd
```

Sin argumentos, el programa entra en **modo interactivo** (`buscar …`, `listar`, `detalle <id>`, `salir`).

## 🔎 Comandos

| Comando | Ejemplo | Qué hace |
|---|---|---|
| `buscar <texto…>` | `buscar defensa madrid` | Busca por texto libre en **todos** los campos. No importan mayúsculas ni acentos (`proteccion` encuentra «Protección»). |
| `listar` | `listar --solo-referencias` | Lista los contactos (con filtros opcionales). |
| `detalle <id>` | `detalle 4` | Ficha completa: teléfono, email, web, sede, notas… |
| `anadir …` | ver abajo | Añade un contacto nuevo al CSV. |
| `ayuda` | `ayuda` | Muestra la ayuda en el idioma elegido. |

**Opciones globales** (antes del comando): `--lang es|en|eu|ast` y `--data <ruta.csv>`.
**Filtros** (en `buscar`/`listar`): `--departamento X`, `--ciudad Y`, `--solo-referencias`.

## ➕ Añadir una persona de referencia

```bash
./buscar.sh anadir --nombre "Ada Ejemplo" --cargo "Jefa de proyecto" \
  --departamento Minsait --sede "Oficina Central" --ciudad Vitoria --pais España \
  --telefono "+34 910 000 000" --email "ada@indra.es" \
  --referencia si --notas "Persona de referencia del equipo X"
```

Se guarda como nueva fila en `datos/contactos.csv` con el siguiente `id` libre.

## 🗄 Formato de datos (`datos/contactos.csv`)

UTF-8, separador `;`, 12 columnas exactas por fila:

`id;nombre;cargo;departamento;sede;ciudad;pais;telefono;email;web;es_referencia;notas`

- Las líneas que empiezan por `#` son comentarios (explican el formato).
- `es_referencia`: `s` = persona de referencia habitual · `n` = contacto general.
- ⚠️ **No uses `;` dentro de un campo** (rompería las columnas).
- Si el CSV no se encuentra, el programa usa una **semilla integrada** de ejemplo.

## 🌐 Idiomas

`--lang es` (español) · `--lang en` (English) · `--lang eu` (euskera) · `--lang ast` (asturianu/bable).
Ejemplo: `./buscar.sh --lang eu buscar minsait`

## 🧪 Pruebas

```bash
./tests/probar.sh     # Linux: compila Java y .NET y ejecuta 30 comprobaciones
tests\probar.cmd      # Windows: pruebas de la versión .NET
```

## 🔒 Privacidad

La base inicial incluye datos **corporativos públicos** (web/teléfono de contacto oficiales, email público del DPO)
y filas marcadas **EJEMPLO** para sustituir. Añade solo datos profesionales públicos o con consentimiento (RGPD).
Guía completa: [docs/GUIA.es.md](GUIA.es.md) · Otros idiomas: [English](README.en.md) · [Euskara](README.eu.md) · [Asturianu](README.ast.md)
