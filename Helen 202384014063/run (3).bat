@echo off
REM Compile and run the Singleton POC on Windows.
if not exist out mkdir out
javac -d out src\demos\*.java
if errorlevel 1 goto fail
java -cp out demos.Main
goto end
:fail
echo Compilation failed. Check the messages above.
:end
pause
REM AI declaration: This file was generated with the assistance of DeepSeek AI.
