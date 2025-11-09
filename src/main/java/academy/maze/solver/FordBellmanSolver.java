package academy.maze.solver;

import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Реализация решателя лабиринта с использованием алгоритма Форда-Беллмана.
 * Этот алгоритм используется для нахождения кратчайших путей от одной вершины ко всем остальным
 * в графе с возможными отрицательными весами ребер.
 */
public class FordBellmanSolver extends AbstractSolver {

    /**
     * Решает задачу поиска пути в лабиринте с использованием алгоритма Форда-Беллмана.
     * Алгоритм работает, поочередно расслабляя все рёбра графа несколько раз.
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

        Map<Point, Integer> distance = new HashMap<>();
        Map<Point, Point> cameFrom = new HashMap<>();
        List<Point> allCells = getAllAccessibleCells(maze);

        initialize(allCells, distance, start);

        boolean updated;
        for (int i = 0; i < allCells.size() - 1; i++) {
            updated = false;
            for (Point cell : allCells) {
                if (distance.get(cell) == Integer.MAX_VALUE) continue;
                if (handleNode(maze, cell, distance, cameFrom)) {
                    updated = true;
                }
            }
            if (!updated) break;
        }

        Optional<Path> path = reconstructPath(cameFrom, start, end);
        path.ifPresent(p -> markPath(maze, p));
        return path;
    }

    /**
     * Обрабатывает текущую клетку и обновляет ее соседей с использованием алгоритма Форда-Беллмана.
     * Расслабляет ребра и обновляет значения расстояний до соседних клеток.
     *
     * @param maze лабиринт
     * @param cell текущая клетка для обработки
     * @param distance карта для хранения расстояний до клеток
     * @param cameFrom карта предков для восстановления пути
     * @return {@code true}, если была выполнена релаксация, иначе {@code false}
     */
    private boolean handleNode(Maze maze,
                               Point cell,
                               Map<Point, Integer> distance,
                               Map<Point, Point> cameFrom) {

        boolean updated = false;
        for (Point neighbor : getNeighbors(maze, cell)) {
            if (relaxEdge(maze, cell, neighbor, distance, cameFrom)) {
                updated = true;
            }
        }
        return updated;
    }

    /**
     * Инициализирует начальные значения для алгоритма Форда-Беллмана.
     * Устанавливает расстояние для всех клеток в бесконечность, кроме стартовой клетки.
     *
     * @param cells все доступные клетки лабиринта
     * @param distance карта для хранения расстояний до клеток
     * @param start стартовая точка
     */
    private void initialize(List<Point> cells, Map<Point, Integer> distance, Point start) {
        for (Point cell : cells) {
            distance.put(cell, Integer.MAX_VALUE);
        }
        distance.put(start, 0);
    }
}
