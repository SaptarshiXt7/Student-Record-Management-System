@echo off
if not exist out mkdir out
javac -d out src\main\java\com\example\studentmanagement\*.java
if errorlevel 1 (
  echo Compilation failed. Check that JDK 17 or later is installed.
  pause
  exit /b 1
)
java -cp out com.example.studentmanagement.Main
pause
