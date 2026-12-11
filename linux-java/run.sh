#!/usr/bin/env bash
# Ejecuta Paginas Amarillas de Indra (Java). Sin argumentos entra en modo interactivo.
set -euo pipefail
cd "$(dirname "$0")"
if [ ! -f paginas-amarillas-indra.jar ]; then ./build.sh; fi
cd ..   # para encontrar datos/contactos.csv
exec java -jar linux-java/paginas-amarillas-indra.jar "$@"
