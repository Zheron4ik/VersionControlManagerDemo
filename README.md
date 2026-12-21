# VersionControlManagerDemo

Консольное demo для библиотеки [VersionControlManager](https://github.com/Zheron4ik/VersionControlManager).

## Предварительное условие
Склонируйте репозиторий библиотеки и выполните в нём `mvn clean install`.
Demo разрешает зависимость через локальный репозиторий .m2 по координатам:
ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager:VersionControlManager:1.0-SNAPSHOT
Без установленного jar сборка demo упадёт с Could not resolve dependencies.

## Сборка и запуск
    mvn clean package
    java -jar target/VersionControlManagerDemo-1.0-SNAPSHOT.jar
## Запуск и ввод путей
При старте программа запрашивает два пути:
1. **Путь к рабочему файлу** (должен существовать, например `report.txt` или `/home/user/work/report.txt`).
2. **Путь к хранилищу** (создаётся командой `init`, например `.vcs`).

## Команды
init | commit <сообщение> | log | checkout <номер> | help | exit

## Хранение
~/work/report.txt — рабочий файл; ~/work/.vcs/ — снимки и history.txt.

