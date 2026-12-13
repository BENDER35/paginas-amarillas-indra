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

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.
