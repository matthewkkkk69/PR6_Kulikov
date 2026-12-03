package ru.mirea.kulikov.pr6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FileDemo {
    public static void main(String[] args) throws IOException {
        Path directory = Files.createTempDirectory("pr6-");
        Path file = directory.resolve("notes.txt");
        try {
            TextFiles.writeNew(file, "Привет, Java!\n");
            System.out.print("Запись и чтение: " + TextFiles.read(file));
            TextFiles.replace(file, "Новый текст.\n");
            System.out.print("Замена: " + TextFiles.read(file));
            TextFiles.append(file, "Добавленная строка.\n");
            System.out.print("После дописывания:\n" + TextFiles.read(file));
        } finally {
            Files.deleteIfExists(file);
            Files.delete(directory);
        }
    }
}
