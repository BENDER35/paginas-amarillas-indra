@echo off
REM Paginas Amarillas de Indra — lanzador Windows (.NET).
REM   buscar.cmd buscar minsait
REM   buscar.cmd --lang eu listar --solo-referencias
REM   buscar.cmd detalle 1
setlocal
cd /d "%~dp0"
call windows-dotnet\buscar.cmd %*
endlocal
