package ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager_demo;

import ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager.Commit;
import ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager.Repository;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path workFile = Path.of("C:\\work\\report.txt");
        Path storeDir = Path.of("C:\\work\\.vcs");
        try {
            Repository repo = new Repository(workFile, storeDir);
            repo.init();
            Commit c1 = repo.commit("первый снимок");
            Commit c2 = repo.commit("второй снимок");
            System.out.println(c1.getNumber() + " " + c2.getNumber());
            for (Commit c : repo.log()) {
                System.out.println(c.getNumber() + " | " + c.getCreatedAt() + " | " + c.getMessage());
            }
        } catch (IOException e) {
            System.out.println("Ошибка диска: " + e.getMessage());
        }
    }
}