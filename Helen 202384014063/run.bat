@echo off
REM Compile and run the SOLID demo on Windows.
if not exist out mkdir out
javac -d out src\solid\*.java
if errorlevel 1 goto fail
java -cp out solid.Main
goto end
:fail
echo Compilation failed. Check the messages above.
:end
pause
REM AI declaration: This file was generated with the assistance of DeepSeek AI.
