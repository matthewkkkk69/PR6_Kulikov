# Практическая работа № 6 по ООАиП

Куликов М. М., УИБО-03-24

Все три задания по коллекциям и все четыре задания по работе с текстовыми файлами.

Откройте корневую папку `PR6_Kulikov` в IntelliJ IDEA. Если IDE запросит SDK, выберите JDK 21. Конфигурации запуска появятся в меню Run.

[Отчёт по практической работе № 6](docs/PR6_Kulikov_Report.pdf)

### Сборка из PowerShell

```powershell
$javaFiles = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
New-Item out -ItemType Directory -Force | Out-Null
javac -encoding UTF-8 -d out $javaFiles
```

```powershell
java -cp out ru.mirea.kulikov.pr6.CollectionsDemo
java -cp out ru.mirea.kulikov.pr6.FileDemo
```

`CollectionsDemo` проверяет `ArrayList`, `LinkedList` и собственный обобщённый `DynamicArrayList`. `FileDemo` выполняет полный цикл на временном файле.

### Работа с выбранным файлом

```powershell
'Первая строка' | java -cp out ru.mirea.kulikov.pr6.FileTasks write notes.txt
java -cp out ru.mirea.kulikov.pr6.FileTasks read notes.txt
'Новый текст' | java -cp out ru.mirea.kulikov.pr6.FileTasks replace notes.txt
'Вторая строка' | java -cp out ru.mirea.kulikov.pr6.FileTasks append notes.txt
```

Для передачи русских строк из Windows PowerShell 5.1 сначала установите `$OutputEncoding = [System.Text.UTF8Encoding]::new($false)`. При ручном вводе завершите ввод сочетанием Ctrl+Z и Enter. Операция `write` создаёт новый файл, `replace` меняет существующий, `append` сохраняет старое содержимое и дописывает новое. Кодировка файла — UTF-8.
