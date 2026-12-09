# Практическая работа №10

Интерфейсы, полиморфизм и замена условной логики.

## Сборка и запуск

Windows (PowerShell):
```powershell
mkdir out -Force
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out ru.edu.pr10.SelfCheck