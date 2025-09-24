@echo off
echo Starting Apartment Management Backend...
echo.
cd /d "%~dp0"
mvn spring-boot:run
pause