package academy.maze.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Класс {@code Maze} представляет лабиринт, содержащий сетку ячеек. */
public final class Maze {
    private final int height;
    private final int width;
    private final CellType[][] grid;

    /**
     * Создает лабиринт заданной высоты и ширины и инициализирует его.
     *
     * @param height высота лабиринта
     * @param width ширина лабиринта
     */
    public Maze(int height, int width) {
        this.height = height;
        this.width = width;
        this.grid = new CellType[height][width];
        initializeMaze();
    }

    /** Инициализирует лабиринт, заполняя его стенами. */
    private void initializeMaze() {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[row][col] = CellType.WALL;
            }
        }
    }

    /**
     * Прорубает случайные стены в лабиринте и возвращает измененную копию.
     *
     * @param random объект SecureRandom для случайных чисел
     * @param numCuts количество стен, которые нужно прорубить
     * @return измененная копия лабиринта
     * @throws IllegalStateException если не удается прорубить стену
     */
    public Maze cutRandomWalls(Random random, int numCuts) {
        Maze copiedMaze = deepCopy();

        List<Point> possibleWalls = new ArrayList<>();
        for (int row = 1; row < copiedMaze.height - 1; row++) {
            for (int col = 1; col < copiedMaze.width - 1; col++) {
                if (copiedMaze.getCell(row, col) == CellType.WALL && hasValidNeighbours(row, col, copiedMaze)) {
                    possibleWalls.add(new Point(row, col));
                }
            }
        }

        if (possibleWalls.isEmpty()) {
            throw new IllegalStateException("Not enough walls to cut");
        }

        int cuts = 0;
        while (cuts < numCuts && !possibleWalls.isEmpty()) {
            int randomIndex = random.nextInt(possibleWalls.size());
            Point wall = possibleWalls.remove(randomIndex);

            int row = wall.x();
            int col = wall.y();

            copiedMaze.setCell(row, col, CellType.ROAD);
            cuts++;

            removeAdjacentWalls(possibleWalls, row, col);
        }

        if (cuts < numCuts) {
            throw new IllegalStateException("Unable to cut through enough walls");
        }

        return copiedMaze;
    }

    /**
     * Проверяет, является ли стена подходящей для прорезания. Стена не должна иметь одного соседа или образовывать угол
     * с соседями.
     *
     * @param row строка ячейки
     * @param col столбец ячейки
     * @param maze лабиринт
     * @return true, если стена подходит для прорезания
     */
    private boolean hasValidNeighbours(int row, int col, Maze maze) {
        int horizontalNeighbours = 0;
        int verticalNeighbours = 0;

        if (col > 0 && maze.getCell(row, col - 1) == CellType.WALL) {
            horizontalNeighbours++;
        }
        if (col < maze.width - 1 && maze.getCell(row, col + 1) == CellType.WALL) {
            horizontalNeighbours++;
        }

        if (row > 0 && maze.getCell(row - 1, col) == CellType.WALL) {
            verticalNeighbours++;
        }
        if (row < maze.height - 1 && maze.getCell(row + 1, col) == CellType.WALL) {
            verticalNeighbours++;
        }

        if (horizontalNeighbours + verticalNeighbours <= 1) {
            return false;
        }

        if (horizontalNeighbours == 1 && verticalNeighbours == 1) {
            return false;
        }

        return (maze.width % 2 != 0 || col != maze.width - 2) && (maze.height % 2 != 0 || row != maze.height - 2);
    }

    /**
     * Удаляет из списка стен те, которые находятся рядом с указанной стеной.
     *
     * @param possibleWalls список возможных стен для прорубания
     * @param row строка прорезаемой стены
     * @param col столбец прорезаемой стены
     */
    private void removeAdjacentWalls(List<Point> possibleWalls, int row, int col) {
        List<Point> toRemove = new ArrayList<>();

        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = col - 1; c <= col + 1; c++) {
                if (r == row && c == col) continue;

                // Combined the nested if statements
                if (r >= 0 && r < height && c >= 0 && c < width && getCell(r, c) == CellType.WALL) {
                    toRemove.add(new Point(r, c));
                }
            }
        }

        possibleWalls.removeAll(toRemove);
    }

    /**
     * Создает глубокую копию лабиринта.
     *
     * @return новая глубокая копия лабиринта
     */
    public Maze deepCopy() {
        Maze copiedMaze = new Maze(this.height, this.width);
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                copiedMaze.setCell(i, j, this.getCell(i, j));
            }
        }
        return copiedMaze;
    }

    /**
     * Проверяет, находится ли заданная клетка в пределах лабиринта.
     *
     * @param cell проверяемая клетка
     * @return {@code true}, если клетка в пределах лабиринта, иначе {@code false}
     */
    public boolean isInBounds(Point cell) {
        int x = cell.x();
        int y = cell.y();
        return x > 0 && x < this.getHeight() - 1 && y > 0 && y < this.getWidth() - 1;
    }

    /**
     * Возвращает ячейку по заданным координатам.
     *
     * @param row строка ячейки
     * @param col столбец ячейки
     * @return ячейка по указанным координатам
     */
    public CellType getCell(int row, int col) {
        return grid[row][col];
    }

    /**
     * Устанавливает тип поверхности для ячейки по заданным координатам.
     *
     * @param row строка ячейки
     * @param col столбец ячейки
     * @param type тип поверхности
     */
    public void setCell(int row, int col, CellType type) {
        grid[row][col] = type;
    }

    /**
     * Возвращает высоту лабиринта.
     *
     * @return высота
     */
    public int getHeight() {
        return height;
    }

    /**
     * Возвращает ширину лабиринта.
     *
     * @return ширина
     */
    public int getWidth() {
        return width;
    }
}
