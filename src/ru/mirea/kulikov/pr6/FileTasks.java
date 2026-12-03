package ru.mirea.kulikov.pr6;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Scanner;

public final class FileTasks {
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.out.println("Параметры: write|read|replace|append <путь к файлу>");
            return;
        }
        Path path = Path.of(args[1]);
        switch (args[0]) {
            case "write" -> TextFiles.writeNew(path, readKeyboard());
            case "read" -> System.out.print(TextFiles.read(path));
            case "replace" -> TextFiles.replace(path, readKeyboard());
            case "append" -> TextFiles.append(path, readKeyboard());
            default -> throw new IllegalArgumentException("Неизвестная операция: " + args[0]);
        }
    }

    private static String readKeyboard() {
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            StringBuilder text = new StringBuilder();
            while (input.hasNextLine()) {
                text.append(input.nextLine()).append(System.lineSeparator());
            }
            return text.toString();
        }
    }
}
