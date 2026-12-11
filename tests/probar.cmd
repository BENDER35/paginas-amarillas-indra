@echo off
REM Pruebas de la version .NET en Windows (equivalente a tests\probar.sh en Linux).
setlocal EnableDelayedExpansion
cd /d "%~dp0\.."
set "PASS=0"
call :run "ayuda contiene titulo" "AMARILLAS DE INDRA" ayuda
call :run "listar incluye Sede central" "Sede central" listar
call :run "buscar minsait" "Minsait" buscar minsait
call :run "buscar sin acentos proteccion" "Proteccion de datos" buscar proteccion
call :run "solo referencias incluye EJEMPLO" "EJEMPLO" listar --solo-referencias
call :run "detalle 1 muestra telefono" "+34 914 805 002" detalle 1
call :run "euskera" "emaitzak" --lang eu buscar minsait
call :run "asturiano" "resultaos" --lang ast buscar minsait
call :run "ingles" "results" --lang en buscar minsait
echo.
echo RESULTADO: %PASS% pruebas superadas
exit /b 0
:run
set "DESC=%~1" & set "ESP=%~2" & shift & shift
for /f "delims=" %%O in ('dotnet run --project windows-dotnet\PaginasAmarillasIndra.csproj -- %* 2^>^&1') do set "OUT=!OUT! %%O"
echo %OUT% | findstr /C:"%ESP%" >nul && echo   PASS  %DESC% & set /a PASS+=1 || echo   FAIL  %DESC%
set "OUT="
goto :eof
