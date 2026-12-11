@echo off
REM Compila Paginas Amarillas de Indra (.NET 8+) para Windows.
setlocal
cd /d "%~dp0"
where dotnet >nul 2>nul || (echo ERROR: no se encontro dotnet. Instala el SDK de .NET 8 o superior desde https://dotnet.microsoft.com/download & exit /b 1)
dotnet publish -c Release -o publish
echo.
echo OK -^> windows-dotnet\publish\PaginasAmarillasIndra.exe
endlocal
