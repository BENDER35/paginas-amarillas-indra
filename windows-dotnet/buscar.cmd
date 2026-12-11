@echo off
REM Atajo de busqueda. Ejemplos:
REM   buscar.cmd buscar minsait
REM   buscar.cmd --lang eu listar --solo-referencias
REM   buscar.cmd detalle 1
setlocal
cd /d "%~dp0\.."
if exist "windows-dotnet\publish\PaginasAmarillasIndra.exe" (
  "windows-dotnet\publish\PaginasAmarillasIndra.exe" %*
) else (
  dotnet run --project windows-dotnet\PaginasAmarillasIndra.csproj -- %*
)
endlocal
