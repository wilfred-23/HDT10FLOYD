@echo off

if "%1"=="run" goto run
if "%1"=="test" goto test
goto compile

:compile
mkdir out 2>nul

javac -d out src\main\java\com\template\*.java

echo Compilacion completada.
exit /b 0

:run
call build.bat

java -cp out com.template.Main

exit /b 0

:test
echo Ejecutando pruebas...
exit /b 0