#!/usr/bin/env bash
# Pruebas automaticas de Paginas Amarillas de Indra (Java + .NET, en Linux).
# Uso:  ./tests/probar.sh        (sale con codigo != 0 si algo falla)
set -uo pipefail
RAIZ="$(cd "$(dirname "$0")/.." && pwd)"
cd "$RAIZ"
PASS=0; FAIL=0
ok()   { PASS=$((PASS+1)); echo "  PASS  $1"; }
ko()   { FAIL=$((FAIL+1)); echo "  FAIL  $1"; }
check() { # check <descripcion> <salida> <texto_esperado>
  case "$2" in *"$3"*) ok "$1";; *) ko "$1 (no se encontro: $3)"; echo "--- salida ---"; echo "$2"; echo "--------------";;
  esac
}

TMP="$(mktemp -d)"; trap 'rm -rf "$TMP"' EXIT
cp datos/contactos.csv "$TMP/contactos.csv"

echo "== Compilando version Java =="
if (cd linux-java && ./build.sh >"$TMP/build-java.log" 2>&1); then ok "javac/jar Java"; else ko "javac/jar Java"; cat "$TMP/build-java.log"; fi
JAVA_CMD=(java -jar linux-java/paginas-amarillas-indra.jar --data "$TMP/contactos.csv")

echo "== Compilando version .NET =="
if dotnet publish windows-dotnet/PaginasAmarillasIndra.csproj -c Release -o "$TMP/dotnet-pub" >"$TMP/build-dotnet.log" 2>&1; then
  ok "dotnet publish .NET"
  DOTNET_CMD=(env DOTNET_ROLL_FORWARD=Major "$TMP/dotnet-pub/PaginasAmarillasIndra" --data "$TMP/contactos.csv")
else
  ko "dotnet publish .NET"; cat "$TMP/build-dotnet.log"; DOTNET_CMD=(dotnet run --project windows-dotnet/PaginasAmarillasIndra.csproj -- --data "$TMP/contactos.csv")
fi

for impl in "JAVA" "DOTNET"; do
  if [ "$impl" = JAVA ]; then CMD=("${JAVA_CMD[@]}"); else CMD=("${DOTNET_CMD[@]}"); fi
  echo "== Pruebas: $impl =="
  out="$("${CMD[@]}" ayuda 2>&1)";        check "$impl ayuda muestra el titulo" "$out" "AMARILLAS DE INDRA"
  out="$("${CMD[@]}" listar 2>&1)";        check "$impl listar incluye sede central" "$out" "Sede central"
  out="$("${CMD[@]}" buscar minsait 2>&1)"; check "$impl buscar 'minsait' (minusculas)" "$out" "Minsait"
  out="$("${CMD[@]}" buscar ALCOBENDAS 2>&1)"; check "$impl buscar 'ALCOBENDAS' (normaliza)" "$out" "Alcobendas"
  out="$("${CMD[@]}" buscar proteccion 2>&1)"; check "$impl buscar sin acentos 'proteccion'" "$out" "Proteccion de datos"
  out="$("${CMD[@]}" buscar zzznada 2>&1)"; check "$impl sin resultados avisa" "$out" "Sin resultados"
  out="$("${CMD[@]}" listar --solo-referencias 2>&1)"; check "$impl --solo-referencias incluye EJEMPLO" "$out" "EJEMPLO"
  out="$("${CMD[@]}" detalle 1 2>&1)";     check "$impl detalle 1 muestra telefono" "$out" "+34 914 805 002"
  out="$("${CMD[@]}" --lang eu buscar minsait 2>&1)"; check "$impl --lang eu responde en euskera" "$out" "emaitzak"
  out="$("${CMD[@]}" --lang ast buscar minsait 2>&1)"; check "$impl --lang ast responde en asturiano" "$out" "resultaos"
  out="$("${CMD[@]}" --lang en buscar minsait 2>&1)"; check "$impl --lang en responde en ingles" "$out" "results"
  # anadir + buscar lo anadido (sobre copia temporal)
  out="$("${CMD[@]}" anadir --nombre "Persona Prueba ZZZ" --cargo "Referencia de prueba" --departamento "Calidad" --ciudad "Vitoria" --referencia si 2>&1)"
  check "$impl anadir confirma" "$out" "añadido"
  out="$("${CMD[@]}" buscar "Persona Prueba ZZZ" --departamento Calidad 2>&1)"
  check "$impl buscar lo anadido con filtro departamento" "$out" "Persona Prueba ZZZ"
  out="$("${CMD[@]}" buscar Vitoria --solo-referencias 2>&1)"
  check "$impl buscar anadido solo-referencias" "$out" "Persona Prueba ZZZ"
done

echo
echo "RESULTADO: $PASS superadas, $FAIL fallidas"
[ "$FAIL" -eq 0 ]
