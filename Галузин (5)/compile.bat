@echo off
echo Компиляция проекта...
if not exist "bin" mkdir bin
javac -d bin -sourcepath src/main/java src/main/java/com/music/*.java
if %errorlevel% == 0 (
    echo Компиляция успешна!
    echo.
    echo Для запуска используйте: run.bat
) else (
    echo Ошибка компиляции!
    pause
)

