@echo off
if not exist beans mkdir beans
javac -cp "jars\*" -s src -d beans src\algorithms\*.java src\characteristics\*.java src\supportGUI\*.java
