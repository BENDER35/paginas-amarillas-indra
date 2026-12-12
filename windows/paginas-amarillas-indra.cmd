@echo off
rem Lanzador Windows para 📒 Páginas Amarillas de Indra (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0paginas-amarillas-indra.ps1" %*
exit /b %ERRORLEVEL%
