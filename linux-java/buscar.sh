#!/usr/bin/env bash
# Atajo de busqueda (Linux/Java). Ejemplos:
#   ./buscar.sh buscar minsait
#   ./buscar.sh --lang eu listar --solo-referencias
#   ./buscar.sh detalle 1
set -euo pipefail
cd "$(dirname "$0")/.."
exec ./linux-java/run.sh "$@"
