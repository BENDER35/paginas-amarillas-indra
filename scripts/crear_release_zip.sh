#!/usr/bin/env bash
# Crea el ZIP de release: codigo fuente + jar de Linux + exe de Windows
# (.NET autocontenido win-x64, no requiere instalar .NET en el destino).
# Uso: ./scripts/crear_release_zip.sh [version]    (defecto: 1.0.0)
set -euo pipefail
cd "$(dirname "$0")/.."
VERSION="${1:-1.0.0}"
NOMBRE="paginas-amarillas-indra-v${VERSION}"
STAGE="/tmp/opencode/${NOMBRE}"
rm -rf "$STAGE" "dist/${NOMBRE}.zip"
mkdir -p "$STAGE" dist

echo "== Compilando Java =="
./linux-java/build.sh

echo "== Compilando Windows (.NET win-x64 autocontenido) =="
if dotnet publish windows-dotnet/PaginasAmarillasIndra.csproj -c Release -r win-x64 \
     --self-contained true -p:PublishSingleFile=true -p:IncludeNativeLibrariesForSelfExtract=true \
     -o windows-dotnet/publish-win > /tmp/opencode/dotnet-win.log 2>&1; then
  echo "  exe autocontenido OK"
else
  echo "  AVISO: fallo el autocontenido; se usa publish normal"; cat /tmp/opencode/dotnet-win.log | tail -n 5
  dotnet publish windows-dotnet/PaginasAmarillasIndra.csproj -c Release -o windows-dotnet/publish-win
fi

echo "== Montando el paquete =="
# Copia el arbol del proyecto sin artefactos ni .git
tar --exclude='./.git' --exclude='./dist' --exclude='./windows-dotnet/bin' \
    --exclude='./windows-dotnet/obj' --exclude='./windows-dotnet/publish-win' \
    --exclude='./linux-java/out' --exclude='./linux-java/*.jar' \
    --exclude='*.user' -cf - . | tar -xf - -C "$STAGE"
# Artefactos compilados listos para usar
cp linux-java/paginas-amarillas-indra.jar "$STAGE/linux-java/"
mkdir -p "$STAGE/windows-dotnet/publish-win"
cp -r windows-dotnet/publish-win/. "$STAGE/windows-dotnet/publish-win/" 2>/dev/null || true
chmod +x "$STAGE/linux-java/run.sh" "$STAGE/linux-java/build.sh" "$STAGE/buscar.sh" "$STAGE/tests/probar.sh" 2>/dev/null || true

cat > "$STAGE/LEEME.txt" <<EOF
PAGINAS AMARILLAS DE INDRA v${VERSION}
====================================
Linux (Java 17+):  ./buscar.sh listar
Windows (.NET):    buscar.cmd listar   (exe en windows-dotnet\\publish-win\\, o compilar.bat)
Interfaz: --lang es|en|eu|ast   Ej.: ./buscar.sh --lang eu buscar minsait
Datos: datos/contactos.csv (editable, separador ;)
Pruebas: ./tests/probar.sh  |  tests\\probar.cmd
Documentacion: README.md y docs/ (es/en/eu/ast)
EOF

(cd /tmp/opencode && zip -qr "${OLDPWD:-$PWD}/dist/${NOMBRE}.zip" "$NOMBRE")
echo "OK -> dist/${NOMBRE}.zip"
ls -lh "dist/${NOMBRE}.zip"
unzip -l "dist/${NOMBRE}.zip" | head -n 25
