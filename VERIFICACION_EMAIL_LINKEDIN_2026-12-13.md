# Verificación email + LinkedIn — paginas_amarillas_indra (v1.1.0, 2026-12-13)

Actualización masiva de la serie `paginas_amarillas_*`: búsqueda por correo y LinkedIn, verificación de correos e importación desde `sc_env_can (open)/enviados.json`.

- LinkedIn corporativo asignado: `https://www.linkedin.com/company/indra`
- Filas con LinkedIn tras la actualización: 3
- Correos con MX correcto en esta pasada: 2
- Correos importados desde enviados.json: 0

## Correos con sintaxis inválida (revisar)

- `email`

## Ficheros de datos

- CSV `datos/contactos.csv`: 24 filas, 3 con LinkedIn

## Idiomas de documentación

- es: `README.md`
- en: `docs/README.en.md`
- eu: `docs/README.eu.md`
- ast: `docs/README.ast.md`

## Búsqueda por correo / LinkedIn

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```


Nota: `email_verificacion` = `ok_mx` (sintaxis + MX), `sintaxis_ok_sin_mx`, `sintaxis_invalida` o `sin_correo_publicado`. La titularidad de los correos importados desde enviados.json se infiere del localpart/dominio y debe confirmarse en la fuente oficial. No se han añadido perfiles personales de LinkedIn sin verificación concluyente.
