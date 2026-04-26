@echo off
echo ============================================================
echo   El Golem Alquimico - Compilando y ejecutando...
echo ============================================================

:: Crear directorio de clases
if not exist "target\classes" mkdir "target\classes"

:: Recolectar todos los archivos .java
set SOURCES=
for /r src\main\java %%f in (*.java) do set SOURCES=!SOURCES! "%%f"

setlocal enabledelayedexpansion
set SOURCES=
for /r src\main\java %%f in (*.java) do set SOURCES=!SOURCES! "%%f"

:: Compilar
echo [1/2] Compilando fuentes Java...
javac -encoding UTF-8 -d target\classes %SOURCES%
if %errorlevel% neq 0 (
    echo ERROR: La compilacion fallo.
    exit /b 1
)

echo [2/2] Ejecutando simulacion...
echo.
java -cp target\classes com.taberna.golem.Main
