package academy.maze.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.jetbrains.annotations.NotNull;

/**
 * Утилита для ввода-вывода лабиринта. Предоставляет методы для чтения лабиринта из файла, сохранения лабиринта в файл,
 * а также для отображения лабиринта на экране.
 */
public class MazeIO {

    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";

    public static String readFromFile(String filePath) throws IOException {
        Path path = Path.of(filePath);
        if (!Files.exists(path)) {
            throw new FileNotFoundException("File " + filePath + " not found");
        }
        return Files.readString(path);
    }

    public static void saveToFile(String mazeString, @NotNull String filePath) throws IOException {
        if (filePath.isBlank()) {
            filePath = "maze.txt";
        }
        Files.writeString(Path.of(filePath), mazeString);
    }

    public static void printMaze(String mazeString) {
        for (char ch : mazeString.toCharArray()) {
            if (ch == '≈') {
                System.out.print(GREEN + ch + RESET);
            } else if (ch == '●') {
                System.out.print(YELLOW + ch + RESET);
            } else {
                System.out.print(ch);
            }
        }
    }
}
