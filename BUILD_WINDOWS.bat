@echo off
java -version
gradle build
if errorlevel 1 pause
