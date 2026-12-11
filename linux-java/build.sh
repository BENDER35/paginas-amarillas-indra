#!/usr/bin/env bash
# Compila Paginas Amarillas de Indra (version Java/Linux) sin dependencias.
set -euo pipefail
cd "$(dirname "$0")"

JAVA_BIN="${JAVA_HOME:+$JAVA_HOME/bin/}"; JAVAC="${JAVA_BIN}javac"; JAR="${JAVA_BIN}jar"
command -v "${JAVAC}" >/dev/null || { echo "ERROR: javac no encontrado. Instala un JDK 17+ (ej.: sudo apt install default-jdk)"; exit 1; }

rm -rf out
mkdir -p out/classes
find src -name '*.java' > out/sources.txt
"${JAVAC}" -encoding UTF-8 -d out/classes @out/sources.txt
printf 'Main-Class: es.indra.paginasamarillas.Main\n' > out/manifest.mf
"${JAR}" --create --file paginas-amarillas-indra.jar --manifest out/manifest.mf -C out/classes .
echo "OK -> linux-java/paginas-amarillas-indra.jar"
