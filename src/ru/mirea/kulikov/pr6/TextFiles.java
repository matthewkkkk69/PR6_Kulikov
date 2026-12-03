package ru.mirea.kulikov.pr6;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class TextFiles {
    private TextFiles() { }

    public static void writeNew(Path path, String content) throws IOException {
        // CREATE_NEW не перезаписывает существующий файл.
        Files.writeString(path, content, StandardCharsets.UTF_8,
                java.nio.file.StandardOpenOption.CREATE_NEW, java.nio.file.StandardOpenOption.WRITE);
    }

    public static String read(Path path) throws IOException {
        try (Reader reader = new FileReader(path.toFile(), StandardCharsets.UTF_8)) {
            StringBuilder result = new StringBuilder();
            char[] buffer = new char[2048];
            int count;
            while ((count = reader.read(buffer)) != -1) {
                result.append(buffer, 0, count);
            }
            return result.toString();
        }
    }

    public static void replace(Path path, String content) throws IOException {
        Files.writeString(path, content, StandardCharsets.UTF_8,
                java.nio.file.StandardOpenOption.WRITE, java.nio.file.StandardOpenOption.TRUNCATE_EXISTING);
    }

    public static void append(Path path, String content) throws IOException {
        Files.writeString(path, content, StandardCharsets.UTF_8, java.nio.file.StandardOpenOption.APPEND);
    }

}
