@echo off
echo Compilation en cours...

"C:\Users\Hp\AppData\Local\Programs\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javac.exe" -d bin src/entity/*.java src/service/*.java src/view/*.java src/App.java

echo Lancement de la Bibliotheque...

"C:\Users\Hp\AppData\Local\Programs\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\java.exe" -cp bin App

pause