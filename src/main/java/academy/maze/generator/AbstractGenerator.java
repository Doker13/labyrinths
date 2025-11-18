package academy.maze.generator;

import academy.maze.model.CellType;
import academy.maze.model.Maze;
import academy.maze.model.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Абстрактный класс {@code AbstractGenerator} предоставляет основные методы для генерации лабиринтов, включая выбор
 * случайного типа прохода и создание связей между клетками.
 *
 * <p>Содержит общий функционал для генераторов лабиринтов.
 */
public abstract class AbstractGenerator implements Generator {
    protected final Random RANDOM;
    private static final int CHANCE = 100;
    private static final int SWAMP_CHANCE = 2;
    private static final int COIN_CHANCE = 3;
    private static final int ROAD_CHANCE = CHANCE - SWAMP_CHANCE - COIN_CHANCE;

    private static final int[][] DIRECTIONS = {
        {-2, 0}, {2, 0}, {0, -2}, {0, 2}
    };

    private boolean isRandomPassageType = true;

    /**
     * Конструктор, инициализирующий генератор с заданным случайным объектом.
     *
     * @param random объект {@link Random} для генерации случайных чисел
     */
    protected AbstractGenerator(Random random) {
        RANDOM = random;
    }

    /**
     * Конструктор, инициализирующий генератор с заданным случайным объектом и будут ли генерироваться поверхности
     * монеты или болота в лабиринте.
     *
     * @param random объект {@link Random} для генерации случайных чисел
     * @param isRandomPassageType будут ли генерироваться поверхности монеты или болота в лабиринте
     */
    protected AbstractGenerator(Random random, boolean isRandomPassageType) {
        this.isRandomPassageType = isRandomPassageType;
        RANDOM = random;
    }

    /**
     * Возвращает случайный тип прохода в зависимости от заданных шансов для различных типов.
     *
     * @return случайный тип прохода {@link CellType}
     */
    protected CellType getPassageType() {
        if (!isRandomPassageType) {
            return CellType.ROAD;
        }

        int roll = RANDOM.nextInt(CHANCE);
        CellType[] types = {CellType.SWAMP, CellType.COIN, CellType.ROAD};
        int[] chances   = {SWAMP_CHANCE,   COIN_CHANCE,   ROAD_CHANCE};

        int cumulative = 0;
        for (int i = 0; i < types.length; i++) {
            cumulative += chances[i];
            if (roll < cumulative) {
                return types[i];
            }
        }
        return CellType.ROAD;
    }

    /**
     * Создает проход между двумя соседними клетками лабиринта.
     *
     * @param maze лабиринт
     * @param firstCell первая клетка прохода
     * @param secondCell вторая клетка прохода
     */
    protected void createPassage(Maze maze, Point firstCell, Point secondCell) {
        if (isInBounds(maze, firstCell)) {
            maze.setCell(firstCell.x(), firstCell.y(), getPassageType());
        }
        if (isInBounds(maze, secondCell)) {
            maze.setCell(secondCell.x(), secondCell.y(), getPassageType());
        }
        int midX = (firstCell.x() + secondCell.x()) / 2;
        int midY = (firstCell.y() + secondCell.y()) / 2;
        Point midCell = new Point(midX, midY);
        if (isInBounds(maze, midCell)) {
            maze.setCell(midX, midY, getPassageType());
        }
    }

    /**
     * Возвращает список непосещенных соседних клеток для заданной клетки.
     *
     * @param maze лабиринт
     * @param cell текущая клетка
     * @param visited массив посещенных клеток
     * @return список непосещенных соседей
     */
    protected List<Point> getUnvisitedNeighbors(Maze maze, Point cell, boolean[][] visited) {
        List<Point> neighbors = new ArrayList<>();
        int x = cell.x();
        int y = cell.y();
        int height = maze.getHeight();
        int width = maze.getWidth();

        for (int[] d : DIRECTIONS) {
            int nx = x + d[0];
            int ny = y + d[1];

            if (nx > 0 && nx < height - 1 && ny > 0 && ny < width - 1 && !visited[nx][ny]) {
                neighbors.add(new Point(nx, ny));
            }
        }
        return neighbors;
    }

    /**
     * Возвращает список посещенных соседних клеток для заданной клетки.
     *
     * @param maze лабиринт
     * @param cell текущая клетка
     * @param visited массив посещенных клеток
     * @return список посещенных соседей
     */
    protected List<Point> getVisitedNeighbors(Maze maze, Point cell, boolean[][] visited) {
        List<Point> neighbors = new ArrayList<>();
        int x = cell.x();
        int y = cell.y();
        int height = maze.getHeight();
        int width = maze.getWidth();

        for (int[] d : DIRECTIONS) {
            int nx = x + d[0];
            int ny = y + d[1];

            if (nx > 0 && nx < height - 1 && ny > 0 && ny < width - 1 && visited[nx][ny]) {
                neighbors.add(new Point(nx, ny));
            }
        }
        return neighbors;
    }

    /**
     * Проверяет, находится ли заданная клетка в пределах лабиринта.
     *
     * @param maze лабиринт
     * @param cell проверяемая клетка
     * @return {@code true}, если клетка в пределах лабиринта, иначе {@code false}
     */
    protected boolean isInBounds(Maze maze, Point cell) {
        int x = cell.x();
        int y = cell.y();
        return x > 0 && x < maze.getHeight() - 1 && y > 0 && y < maze.getWidth() - 1;
    }

    /**
     * Проверяет размер лабиринта на корректность.
     *
     * @param width ширина лабиринта
     * @param height высота лабиринта
     * @throws IllegalArgumentException если ширина или высота меньше 3
     */
    protected void validateSize(int width, int height) {
        if (width < 3 || height < 3) {
            throw new IllegalArgumentException("Width and height of the maze must be at least 1");
        }
    }

    /**
     * Возвращает случайную стартовую точку для генерации лабиринта.
     *
     * @param width ширина лабиринта
     * @param height высота лабиринта
     * @return случайная точка начала пути
     */
    protected Point getRandomStartPoint(int width, int height) {
        int numRowCells = (height - 1) / 2;
        int numColCells = (width - 1) / 2;
        int startX = RANDOM.nextInt(numRowCells) * 2 + 1;
        int startY = RANDOM.nextInt(numColCells) * 2 + 1;
        return new Point(startX, startY);
    }

    /**
     * Возвращает случайного соседа из списка.
     *
     * @param neighbors список соседей
     * @return случайный сосед
     */
    protected Point getRandomNeighbor(List<Point> neighbors) {
        return neighbors.get(RANDOM.nextInt(neighbors.size()));
    }
}
