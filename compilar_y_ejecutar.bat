@echo off
color 0A
title Sistema de Gestion - Actividad 3

cls
echo.
echo ========================================
echo   COMPILANDO PROYECTO...
echo ========================================
echo.

:: Crear carpeta bin
if not exist "bin" mkdir "bin"

:: Compilar TODO el proyecto
javac -encoding UTF-8 -d bin -cp "lib\mysql-connector-j-9.6.0.jar" -sourcepath src ^
    src\Main.java ^
    src\database\*.java ^
    src\excepciones\*.java ^
    src\concurrencia\*.java ^
    src\utilidad\*.java ^
    src\modelos\*.java ^
    src\operaciones\*.java ^
    src\estrategias\*.java ^
    src\memento\*.java

if %errorlevel% == 0 (
    echo.
    echo [OK] COMPILACION EXITOSA
    echo.
    echo ========================================
    echo   EJECUTANDO PROGRAMA...
    echo ========================================
    echo.
    
    :: Ejecutar
    java -cp "bin;lib\mysql-connector-j-9.6.0.jar" Main
) else (
    echo.
    echo [ERROR] FALLO EN COMPILACION
    echo Revise los errores arriba.
)

echo.
echo ========================================
echo.
pause