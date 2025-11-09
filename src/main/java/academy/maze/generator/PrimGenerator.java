package academy.maze.generator;

import academy.maze.model.Edge;
import academy.maze.model.Maze;
import academy.maze.model.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Класс {@code PrimGenerator} реализует генератор лабиринта с использованием алгоритма Прима.
 *
 * <p>Алгоритм Прима строит лабиринт, добавляя случайные стены и соединяя их с уже посещенными клетками.</p>
 */
public class PrimGenerator extends AbstractGenerator {

    protected PrimGenerator(Random random) {
        super(random);
    }

    protected PrimGenerator(Random random, boolean isRandomPassageType) {
        super(random, isRandomPassageType);
    }

    /**
     * Генерирует лабиринт алгоритмом Прима.
     *
     * @param width ширина лабиринта.
     * @param height высота лабиринта.
     * @return лабиринт
     * @throws IllegalArgumentException если невозможно сгенерировать лабиринт.
     */
    public Maze generate(int width, int height) {
        validateSize(width, height);
        Maze maze = new Maze(height, width);
        boolean[][] visited = new boolean[height][width];

        Point start = getRandomStartPoint(width, height);
        visited[start.x()][start.y()] = true;
        maze.setCell(start.x(), start.y(), getPassageType());

        List<Edge> walls = new ArrayList<>();
        addNeighborWalls(maze, start, visited, walls);

        while (!walls.isEmpty()) {
            handleCell(maze, visited, walls);
        }

        return maze;
    }

    /**
     * Обрабатывает стену и соединяет клетки, если это возможно.
     *
     * @param maze лабиринт
     * @param visited массив посещенных клеток
     * @param walls список стен, которые могут быть преобразованы в проходы
     */
    private void handleCell(Maze maze, boolean[][] visited, List<Edge> walls) {
        Edge wall = getRandomWall(walls);
        Point first = wall.first();
        Point second = wall.second();

        if (isValidConnection(maze, visited, first, second)) {
            createPassage(maze, first, second);

            Point newCell = visited[first.x()][first.y()] ? second : first;
            visited[newCell.x()][newCell.y()] = true;
            addNeighborWalls(maze, newCell, visited, walls);
        }

        walls.remove(wall);
    }

    /**
     * Добавляет соседние стены в список, если они не были посещены.
     *
     * @param maze лабиринт
     * @param cell текущая клетка
     * @param visited массив посещенных клеток
     * @param walls список стен
     */
    private void addNeighborWalls(Maze maze, Point cell, boolean[][] visited, List<Edge> walls) {
        int x = cell.x();
        int y = cell.y();

        if (x > 1 && !visited[x - 2][y]) walls.add(new Edge(cell, new Point(x - 2, y)));
        if (x < maze.getHeight() - 2 && !visited[x + 2][y]) walls.add(new Edge(cell, new Point(x + 2, y)));
        if (y > 1 && !visited[x][y - 2]) walls.add(new Edge(cell, new Point(x, y - 2)));
        if (y < maze.getWidth() - 2 && !visited[x][y + 2]) walls.add(new Edge(cell, new Point(x, y + 2)));
    }

    /**
     * Проверяет, является ли соединение между двумя клетками допустимым.
     *
     * @param maze лабиринт
     * @param visited массив посещенных клеток
     * @param a первая клетка
     * @param b вторая клетка
     * @return {@code true}, если соединение допустимо, иначе {@code false}
     */
    private boolean isValidConnection(Maze maze, boolean[][] visited, Point a, Point b) {
        return isInBounds(maze, a) && isInBounds(maze, b)
            && (visited[a.x()][a.y()] ^ visited[b.x()][b.y()]);
    }

    /**
     * Возвращает случайную стену из списка.
     *
     * @param walls список стен
     * @return случайная стена
     */
    private Edge getRandomWall(List<Edge> walls) {
        return walls.get(RANDOM.nextInt(walls.size()));
    }
}
