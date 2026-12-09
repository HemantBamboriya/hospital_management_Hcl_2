@echo off
setlocal
cd /d "%~dp0"

where javac >nul 2>nul
if errorlevel 1 (
    echo ERROR: javac was not found. Install JDK 17 or newer and add its bin folder to PATH.
    pause
    exit /b 1
)

if not exist target\classes mkdir target\classes
javac --release 17 -encoding UTF-8 -sourcepath src\main\java -d target\classes src\main\java\hospital\Main.java
if errorlevel 1 (
    echo.
    echo Compilation failed. Check the first error above and confirm the terminal uses JDK 17 or newer.
    pause
    exit /b 1
)

java -cp target\classes hospital.Main
if errorlevel 1 pause
endlocal
