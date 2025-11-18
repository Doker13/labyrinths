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
 * Реализация решателя лабиринта с использованием алгоритма A*. Алгоритм A* комбинирует поиск в ширину и эвристическое
 * расстояние, чтобы найти кратчайший путь от начальной точки до конечной с учетом стоимости пути.
 */
public class AStarSolver extends AbstractSolver {

    /**
     * Решает задачу поиска пути в лабиринте с использованием алгоритма A*.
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
        Map<Point, Integer> gScore = new HashMap<>();
        Map<Point, Integer> fScore = new HashMap<>();
        Map<Point, Point> cameFrom = new HashMap<>();
        Set<Point> visited = new HashSet<>();

        initialize(start, end, gScore, fScore, queue);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            Point cell = current.point();

            if (!visited.add(cell)) continue;
            if (cell.equals(end)) {
                Optional<Path> path = reconstructPath(cameFrom, start, end);
                path.ifPresent(p -> markPath(maze, p));
                return path;
            }

            handleNode(maze, queue, gScore, fScore, cameFrom, visited, cell, end);
        }

        return Optional.empty();
    }

    /**
     * Обрабатывает текущую клетку и обновляет при необходимости соседние клетки. Добавляет их в очередь с приоритетом и
     * обновляет стоимость пути.
     *
     * @param maze лабиринт
     * @param queue очередь с приоритетом
     * @param gScore карта для хранения текущей стоимости пути до каждой клетки
     * @param fScore карта для хранения эвристической стоимости пути до конечной точки
     * @param cameFrom карта предков для восстановления пути
     * @param visited множество посещенных клеток
     * @param cell текущая клетка для обработки
     * @param end конечная точка
     */
    private void handleNode(
            Maze maze,
            PriorityQueue<Node> queue,
            Map<Point, Integer> gScore,
            Map<Point, Integer> fScore,
            Map<Point, Point> cameFrom,
            Set<Point> visited,
            Point cell,
            Point end) {

        for (Point neighbor : getNeighbors(maze, cell)) {
            if (visited.contains(neighbor)) continue;

            int tentativeG = gScore.get(cell) + getCellWeight(maze, neighbor);
            if (tentativeG < gScore.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                gScore.put(neighbor, tentativeG);
                int f = tentativeG + (int) heuristic(neighbor, end);
                fScore.put(neighbor, f);
                cameFrom.put(neighbor, cell);
                queue.add(new Node(neighbor, f));
            }
        }
    }

    /**
     * Инициализирует начальные значения для алгоритма. Устанавливает стоимость для начальной клетки и добавляет ее в
     * очередь.
     *
     * @param start стартовая точка
     * @param end конечная точка
     * @param gScore карта для хранения стоимости пути
     * @param fScore карта для хранения эвристической стоимости пути
     * @param queue очередь с приоритетом
     */
    private void initialize(
            Point start, Point end, Map<Point, Integer> gScore, Map<Point, Integer> fScore, PriorityQueue<Node> queue) {
        gScore.put(start, 0);
        fScore.put(start, (int) heuristic(start, end));
        queue.add(new Node(start, fScore.get(start)));
    }

    /**
     * Рассчитывает эвристическое расстояние между двумя клетками с использованием манхэттенского расстояния (разница по
     * оси X + разница по оси Y).
     *
     * @param a первая клетка
     * @param b вторая клетка
     * @return эвристическое расстояние между клетками
     */
    public double heuristic(Point a, Point b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }
}
