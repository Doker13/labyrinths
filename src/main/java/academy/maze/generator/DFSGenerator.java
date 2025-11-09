package academy.maze.generator;

import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;

/**
 * Класс {@code DFSGenerator} реализует генератор лабиринта с использованием алгоритма поиска в глубину (DFS).
 *
 * <p>Алгоритм использует стек для хранения пути и рекурсивно исследует непосещенные клетки, создавая проходы.
 */
public class DFSGenerator extends AbstractGenerator {

    protected DFSGenerator(Random random) {
        super(random);
    }

    protected DFSGenerator(Random random, boolean isRandomPassageType) {
        super(random, isRandomPassageType);
    }

    /**
     * Генерирует лабиринт алгоритмом DFS.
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
        Path path = new Path(new ArrayDeque<>());
        path.points().push(start);
        visited[start.x()][start.y()] = true;
        maze.setCell(start.x(), start.y(), getPassageType());
        while (!path.points().isEmpty()) {
            handleCell(maze, visited, path);
        }
        return maze;
    }

    /**
     * Обрабатывает текущую клетку лабиринта.
     *
     * @param maze лабиринт
     * @param visited массив посещенных клеток
     * @param path путь, хранящий текущие клетки
     */
    private void handleCell(Maze maze, boolean[][] visited, Path path) {
        Point current = path.points().peek();
        assert current != null;
        List<Point> unvisitedNeighbors = getUnvisitedNeighbors(maze, current, visited);
        if (!unvisitedNeighbors.isEmpty()) {
            Point next = getRandomNeighbor(unvisitedNeighbors);
            createPassage(maze, current, next);
            visited[next.x()][next.y()] = true;
            path.points().push(next);
        } else {
            path.points().pop();
        }
    }
}
