package academy.maze.solver;

import academy.maze.model.Maze;
import academy.maze.model.Node;
import academy.maze.model.Path;
import academy.maze.model.Point;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Реализация решателя лабиринта с использованием алгоритма Дейкстры.
 * Алгоритм Дейкстры используется для нахождения кратчайшего пути от начальной точки до конечной
 * с учетом всех возможных путей, без использования эвристики.
 */
public class DijkstraSolver extends AbstractSolver {

    /**
     * Решает задачу поиска пути в лабиринте с использованием алгоритма Дейкстры.
     *
     * @param maze лабиринт, в котором необходимо найти путь
     * @param start стартовая точка
     * @param end конечная точка
     * @return путь, если он найден, иначе {@code Optional.empty()}
     */
    public Optional<Path> solve(Maze maze, Point start, Point end) {
        start = swapCoordinates(start);
        end = swapCoordinates(end);
        validatePoints(maze, start, end);

        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingInt(Node::cost));
        Map<Point, Integer> distance = new HashMap<>();
        Map<Point, Point> cameFrom = new HashMap<>();
        Set<Point> visited = new HashSet<>();

        initialize(start, queue, distance);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            Point cell = current.point();

            if (!visited.add(cell)) continue;

            if (handleNode(maze, end, queue, distance, cameFrom, visited, cell)) {
                return reconstructPath(cameFrom, start, end).map(path -> {
                    markPath(maze, path);
                    return path;
                });
            }
        }

        return Optional.empty();
    }

    /**
     * Обрабатывает текущую клетку и обновляет ее соседей с использованием алгоритма Дейкстры.
     * Расслабляет ребра и добавляет обновленные клетки в очередь с приоритетом.
     *
     * @param maze лабиринт
     * @param end конечная точка
     * @param queue очередь с приоритетом
     * @param distance карта для хранения расстояний до каждой клетки
     * @param cameFrom карта предков для восстановления пути
     * @param visited множество посещенных клеток
     * @param cell текущая клетка для обработки
     * @return {@code true}, если путь найден, иначе {@code false}
     */
    private boolean handleNode(Maze maze,
                               Point end,
                               PriorityQueue<Node> queue,
                               Map<Point, Integer> distance,
                               Map<Point, Point> cameFrom,
                               Set<Point> visited,
                               Point cell) {

        if (cell.equals(end)) return true;

        for (Point neighbor : getNeighbors(maze, cell)) {
            if (visited.contains(neighbor)) continue;
            if (relaxEdge(maze, cell, neighbor, distance, cameFrom)) {
                queue.add(new Node(neighbor, distance.get(neighbor)));
            }
        }

        return false;
    }

    /**
     * Инициализирует начальные значения для алгоритма Дейкстры.
     * Устанавливает расстояние для начальной клетки и добавляет ее в очередь с приоритетом.
     *
     * @param start стартовая точка
     * @param queue очередь с приоритетом
     * @param distance карта для хранения расстояний до клеток
     */
    private void initialize(Point start, PriorityQueue<Node> queue, Map<Point, Integer> distance) {
        distance.put(start, 0);
        queue.add(new Node(start, 0));
    }

}
