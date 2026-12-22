package ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager_demo;

import ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager.Commit;
import ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Путь к рабочему файлу: ");
        String workPath = scanner.nextLine().trim();
        if (workPath.isEmpty()) {
            System.out.println("Путь к файлу не может быть пустым");
            return;
        }
        Path workFile = Path.of(workPath);
        if (!Files.exists(workFile)) {
            System.out.println("Файл не найден: " + workFile);
            return;
        }

        System.out.print("Путь к хранилищу (например, .vcs): ");
        String storePath = scanner.nextLine().trim();
        if (storePath.isEmpty()) {
            System.out.println("Путь к хранилищу не может быть пустым");
            return;
        }
        Path storeDir = Path.of(storePath);

        Repository repo;
        try {
            repo = new Repository(workFile, storeDir);
        } catch (IOException e) {
            System.out.println("Не открыть историю: " + e.getMessage());
            return;
        }

        boolean running = true;
        while (running) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+", 2);
            String command = parts[0];
            String argument = parts.length > 1 ? parts[1] : "";
            try {
                switch (command) {
                    case "init":
                        repo.init();
                        System.out.println("Хранилище готово: " + repo.getStoreDir());
                        break;
                    case "commit":
                        try {
                            Commit c = repo.commit(argument);
                            System.out.println("Коммит " + c.getNumber() + ": " + c.getMessage());
                        } catch (IllegalArgumentException e) {
                            System.out.println("Ошибка: " + e.getMessage());
                        }
                        break;
                    case "log":
                        for (Commit c : repo.log()) {
                            System.out.println(c.getNumber() + " | " + c.getCreatedAt() + " | " + c.getMessage());
                        }
                        break;
                    case "checkout":
                        try {
                            int n = Integer.parseInt(argument);
                            repo.checkout(n);
                            System.out.println("Восстановлена версия " + n);
                        } catch (NumberFormatException e) {
                            System.out.println("Номер версии должен быть числом: " + argument);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Ошибка: " + e.getMessage());
                        }
                        break;
                    case "help":
                        System.out.println("init | commit <msg> | log | checkout <n> | exit");
                        System.out.println("init                 — создать хранилище");
                        System.out.println("commit <сообщение>   — сохранить снимок файла");
                        System.out.println("log                  — история коммитов");
                        System.out.println("checkout <номер>     — восстановить версию");
                        System.out.println("exit                 — выход");
                        break;
                    case "exit":
                        running = false;
                        break;
                    default:
                        System.out.println("Неизвестная команда: " + command + ". Введите help.");
                }
            } catch (IOException e) {
                System.out.println("Ошибка диска: " + e.getMessage());
            }
        }
        System.out.println("Пока.");
    }
}