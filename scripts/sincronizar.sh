#!/usr/bin/env bash
# Sincronizacion MANUAL bidireccional (para el mantenedor, desde su PC):
# empuja main+tags a GitHub y a GitLab solo si falta el commit (antibucle).
# Los espejos automaticos de CI hacen esto mismo en cada push; este script
# sirve como red de seguridad y para publicar releases a mano.
#
# Uso: ./scripts/sincronizar.sh
set -euo pipefail
cd "$(dirname "$0")/.."

HEAD_SHA="$(git rev-parse HEAD)"
for REMOTO in origin gitlab; do
  URL="$(git remote get-url "$REMOTO")"
  REMOTO_SHA="$(git ls-remote "$URL" refs/heads/main | awk '{print $1}')"
  echo "[$REMOTO] remoto=$REMOTO_SHA local=$HEAD_SHA"
  if [ "$HEAD_SHA" = "$REMOTO_SHA" ]; then
    echo "  ya sincronizado, nada que hacer."
  else
    git push "$REMOTO" HEAD:main
    git push "$REMOTO" --tags || true
    echo "  sincronizado."
  fi
done
echo "OK: GitHub y GitLab tienen el mismo HEAD ($HEAD_SHA)."
