package ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager_demo;

import ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager.Commit;
import ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager.Repository;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Path workFile = Path.of(System.getProperty("user.home"), "work", "report.txt");
        Path storeDir = Path.of(System.getProperty("user.home"), "work", ".vcs");
        Scanner scanner = new Scanner(System.in);
        try {
            Repository repo = new Repository(workFile, storeDir);
            boolean running = true;
            while (running) {
                System.out.print("> ");
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\s+", 2);
                String command = parts[0];
                switch (command) {
                    case "log":
                        for (Commit c : repo.log()) {
                            System.out.println(c.getNumber() + " | " + c.getCreatedAt() + " | " + c.getMessage());
                        }
                        break;
                    case "help":
                        System.out.println("init | commit <msg> | log | checkout <n> | exit");
                        break;
                    case "exit":
                        running = false;
                        break;
                    default:
                        System.out.println("Неизвестная команда: " + command);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка диска: " + e.getMessage());
        }
        System.out.println("Пока.");
    }
}