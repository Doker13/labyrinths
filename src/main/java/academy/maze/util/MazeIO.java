package academy.maze.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.jetbrains.annotations.NotNull;

/**
 * Утилита для ввода-вывода лабиринта.
 * Предоставляет методы для чтения лабиринта из файла, сохранения лабиринта в файл,
 * а также для отображения лабиринта на экране.
 */
public class MazeIO {

    private final static String RESET = "\u001B[0m";
    private final static String GREEN = "\u001B[32m";
    private final static String YELLOW = "\u001B[33m";

    /**
     * Читает строковое представление лабиринта из файла.
     *
     * @param filePath путь к файлу
     * @return строковое представление лабиринта
     * @throws IOException если файл не найден или ошибка чтения
     */
    public static String readFromFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            throw new FileNotFoundException("File " + filePath + " not found");
        }
        return Files.readString(path);
    }

    /**
     * Сохраняет строковое представление лабиринта в файл.
     *
     * @param mazeString строковое представление лабиринта
     * @param filePath путь к файлу для сохранения
     * @throws IOException если ошибка записи в файл
     */
    public static void saveToFile(String mazeString, @NotNull String filePath) throws IOException {
        if (filePath.isBlank()) {
            filePath = "maze.txt";
        }
        Files.writeString(Paths.get(filePath), mazeString);
    }

    /**
     * Выводит лабиринт на экран с цветовой подсветкой для определённых символов.
     *
     * @param mazeString строковое представление лабиринта
     */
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
