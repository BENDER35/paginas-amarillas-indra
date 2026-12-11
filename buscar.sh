#!/usr/bin/env bash
# Paginas Amarillas de Indra — lanzador Linux (Java).
# Ejemplos:
#   ./buscar.sh buscar minsait
#   ./buscar.sh --lang ast listar --solo-referencias
#   ./buscar.sh detalle 1
#   ./buscar.sh              (sin argumentos: modo interactivo)
set -euo pipefail
cd "$(dirname "$0")"
exec ./linux-java/run.sh "$@"
