package academy.maze.util;

/** Класс {@code MazeSizeValidator} валидирует размеры лабиринта. */
public class MazeSizeValidator {

    /**
     * Проверяет размер лабиринта на корректность.
     *
     * @param width ширина лабиринта
     * @param height высота лабиринта
     * @throws IllegalArgumentException если ширина или высота меньше 1
     */
    public static void validateSize(int width, int height) {
        if (width < 1 || height < 1) {
            throw new IllegalArgumentException("Width and height of the maze must be at least 1");
        }
    }
}
