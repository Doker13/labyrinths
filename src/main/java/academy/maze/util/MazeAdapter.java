package academy.maze.util;

import academy.maze.model.CellType;
import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import java.util.Stack;

/**
 * Адаптер для преобразования лабиринта между различными представлениями (ASCII, Unicode).
 * Предоставляет методы для преобразования лабиринтов в строковые представления
 * в формате ASCII и Unicode, а также для восстановления лабиринта из строкового
 * представления в эти форматы.
 */
public class MazeAdapter {

    private static final char ROAD = ' ';
    private static final char PATH = '.';
    private static final char PATH_BEGIN = 'O';
    private static final char PATH_END = 'X';

    private static final char SWAMP_ASCII = '*';
    private static final char COIN_ASCII = '+';
    private static final char WALL_ASCII = '#';

    private static final char SWAMP_UNI = '≈';
    private static final char COIN_UNI = '●';
    private static final char WALL_UNI = '█';

    /**
     * Преобразует лабиринт в строку в формате ASCII.
     *
     * @param maze лабиринт для преобразования
     * @return строковое представление лабиринта в формате ASCII
     */
    public static String mazeToAscii(Maze maze) {
        return getStringFromMaze(maze, WALL_ASCII, ROAD, SWAMP_ASCII, COIN_ASCII);
    }

    /**
     * Преобразует лабиринт в строку в формате Unicode.
     *
     * @param maze лабиринт для преобразования
     * @return строковое представление лабиринта в формате Unicode
     */
    public static String mazeToUnicode(Maze maze) {
        return getStringFromMaze(maze, WALL_UNI, ROAD, SWAMP_UNI, COIN_UNI);
    }

    /**
     * Преобразует лабиринт в строку в формате ASCII с учётом пути.
     *
     * @param maze лабиринт для преобразования
     * @param path путь, который будет отмечен в лабиринте
     * @return строковое представление лабиринта в формате ASCII с путем
     */
    public static String mazeToAscii(Maze maze, Path path) {
        return getStringFromMazeWithPath(maze, path, WALL_ASCII, ROAD, SWAMP_ASCII, COIN_ASCII);
    }

    /**
     * Преобразует лабиринт в строку в формате Unicode с учётом пути.
     *
     * @param maze лабиринт для преобразования
     * @param path путь, который будет отмечен в лабиринте
     * @return строковое представление лабиринта в формате Unicode с путем
     */
    public static String mazeToUnicode(Maze maze, Path path) {
        return getStringFromMazeWithPath(maze, path, WALL_UNI, ROAD, SWAMP_UNI, COIN_UNI);
    }

    /**
     * Преобразует лабиринт в двумерный массив символов.
     *
     * @param maze лабиринт для преобразования
     * @param wallChar символ для стены
     * @param roadChar символ для дороги
     * @param swampChar символ для болота
     * @param coinChar символ для монеты
     * @return двумерный массив символов, представляющий лабиринт
     */
    private static char[][] getGridFromMaze(Maze maze,
                                            char wallChar,
                                            char roadChar,
                                            char swampChar,
                                            char coinChar) {
        char[][] grid = new char[maze.getHeight()][maze.getWidth()];
        for (int r = 0; r < maze.getHeight(); r++) {
            for (int c = 0; c < maze.getWidth(); c++) {
                grid[r][c] = switch (maze.getCell(r, c)) {
                    case WALL -> wallChar;
                    case ROAD -> roadChar;
                    case SWAMP -> swampChar;
                    case COIN -> coinChar;
                };
            }
        }
        return grid;
    }

    /**
     * Преобразует лабиринт в строку, используя переданные символы для стен, дорог и других объектов.
     *
     * @param maze лабиринт для преобразования
     * @param wallChar символ для стены
     * @param roadChar символ для дороги
     * @param swampChar символ для болота
     * @param coinChar символ для монеты
     * @return строковое представление лабиринта
     */
    private static String getStringFromMaze(Maze maze,
                                            char wallChar,
                                            char roadChar,
                                            char swampChar,
                                            char coinChar) {
        char[][] grid = getGridFromMaze(maze, wallChar, roadChar, swampChar, coinChar);
        return matrixToString(grid);
    }

    /**
     * Преобразует лабиринт с учётом пути в строку, используя переданные символы для стен, дорог и других объектов.
     *
     * @param maze лабиринт для преобразования
     * @param path путь, который будет отображён в лабиринте
     * @param wallChar символ для стены
     * @param roadChar символ для дороги
     * @param swampChar символ для болота
     * @param coinChar символ для монеты
     * @return строковое представление лабиринта с путём
     */
    private static String getStringFromMazeWithPath(Maze maze,
                                                    Path path,
                                                    char wallChar,
                                                    char roadChar,
                                                    char swampChar,
                                                    char coinChar) {
        char[][] grid = getGridFromMaze(maze, wallChar, roadChar, swampChar, coinChar);

        if (path == null || path.points().isEmpty())
            return matrixToString(grid);

        Stack<Point> points = path.points();

        for (int i = 0; i < points.size(); i++) {
            Point p = points.get(i);
            if (maze.getCell(p.x(), p.y()) == CellType.WALL)
                throw new IllegalArgumentException("Path intersects a wall at: " + p.x() + ", " + p.y());
            char mark = (i == 0) ? PATH_BEGIN : (i == points.size() - 1 ? PATH_END : PATH);
            grid[p.x()][p.y()] = mark;
        }

        return matrixToString(grid);
    }

    /**
     * Преобразует двумерный массив символов в строку.
     *
     * @param grid двумерный массив символов
     * @return строковое представление лабиринта
     */
    private static String matrixToString(char[][] grid) {
        StringBuilder sb = new StringBuilder();
        for (char[] row : grid) {
            sb.append(row);
            sb.append('\n');
        }
        return sb.toString();
    }

    /**
     * Преобразует строку в лабиринт в формате ASCII.
     *
     * @param str строковое представление лабиринта в формате ASCII
     * @return лабиринт, полученный из строки
     */
    public static Maze asciiToMaze(String str) {
        return getMazeFromString(str, WALL_ASCII, ROAD, SWAMP_ASCII, COIN_ASCII, PATH, PATH_BEGIN, PATH_END);
    }

    /**
     * Преобразует строку в лабиринт в формате Unicode.
     *
     * @param str строковое представление лабиринта в формате Unicode
     * @return лабиринт, полученный из строки
     */
    public static Maze unicodeToMaze(String str) {
        return getMazeFromString(str, WALL_UNI, ROAD, SWAMP_UNI, COIN_UNI, PATH, PATH_BEGIN, PATH_END);
    }

    /**
     * Преобразует строку в лабиринт, используя переданные символы для стен, дорог и других объектов.
     *
     * @param str строковое представление лабиринта
     * @param wallChar символ для стены
     * @param roadChar символ для дороги
     * @param swampChar символ для болота
     * @param coinChar символ для монеты
     * @param pathChar символ для пути
     * @param pathBeginChar символ для начальной точки пути
     * @param pathEndChar символ для конечной точки пути
     * @return лабиринт, полученный из строки
     */
    private static Maze getMazeFromString(String str,
                                          char wallChar,
                                          char roadChar,
                                          char swampChar,
                                          char coinChar,
                                          char pathChar,
                                          char pathBeginChar,
                                          char pathEndChar) {
        String[] rows = str.strip().split("\n");
        int height = rows.length;
        int width = rows[0].length();
        Maze maze = new Maze(height, width);
        for (int r = 0; r < height; r++) {
            String cells = rows[r];
            if (cells.length() != width) throw new IllegalArgumentException("Corrupted maze structure");
            for (int c = 0; c < width; c++) {
                char ch = cells.charAt(c);
                CellType type;
                if (ch == wallChar) type = CellType.WALL;
                else if (ch == roadChar || ch == pathChar || ch == pathBeginChar || ch == pathEndChar)
                    type = CellType.ROAD;
                else if (ch == swampChar) type = CellType.SWAMP;
                else if (ch == coinChar) type = CellType.COIN;
                else throw new IllegalArgumentException("Unexpected symbol in maze: " + ch);
                maze.setCell(r, c, type);
            }
        }
        validateWalls(maze);
        return maze;
    }

    /**
     * Проверяет корректность внешних стен лабиринта.
     *
     * @param maze лабиринт для проверки
     * @throws IllegalArgumentException если внешние стены некорректны
     */
    private static void validateWalls(Maze maze) {
        int h = maze.getHeight(), w = maze.getWidth();
        for (int i = 0; i < w; i++) {
            if (maze.getCell(0, i) != CellType.WALL || maze.getCell(h - 1, i) != CellType.WALL)
                throw new IllegalArgumentException("Corrupted outer boundary of maze");
        }
        for (int i = 0; i < h; i++) {
            if (maze.getCell(i, 0) != CellType.WALL || maze.getCell(i, w - 1) != CellType.WALL)
                throw new IllegalArgumentException("Corrupted outer boundary of maze");
        }
    }
}
