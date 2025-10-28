@echo off
REM Run the HMS application from project root
setlocal
cd /d "%~dp0"
javac -cp "lib/sqlite-jdbc-3.46.0.0.jar;lib/slf4j-api-2.0.16.jar;lib/slf4j-simple-2.0.16.jar;src" src\client\*.java
if errorlevel 1 (
  echo Compilation failed.
  pause
  exit /b 1
)
java -cp "lib/sqlite-jdbc-3.46.0.0.jar;lib/slf4j-api-2.0.16.jar;lib/slf4j-simple-2.0.16.jar;src" client.Login
endlocal
pause