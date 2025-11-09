package academy.maze.solver;

import academy.maze.model.CellType;
import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Stack;

/**
 * Абстрактный класс {@code AbstractSolver} реализует общие методы для решения лабиринтов.
 * Этот класс предоставляет базовый функционал для поиска путей и обработки клеток лабиринта.
 */
public abstract class AbstractSolver implements Solver {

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
        return (x >= 0 && x < maze.getHeight()) && (y >= 0 && y < maze.getWidth());
    }

    /**
     * Возвращает список соседних клеток для заданной клетки, которые находятся в пределах лабиринта
     * и не являются стенами.
     *
     * @param maze лабиринт
     * @param cell текущая клетка
     * @return список соседних клеток, которые являются допустимыми (не стены)
     */
    protected List<Point> getNeighbors(Maze maze, Point cell) {
        List<Point> neighbors = new ArrayList<>();
        int x = cell.x();
        int y = cell.y();

        Point[] possible = {
            new Point(x - 1, y),
            new Point(x + 1, y),
            new Point(x, y - 1),
            new Point(x, y + 1)
        };

        for (Point p : possible) {
            if (isInBounds(maze, p) && maze.getCell(p.x(), p.y()) != CellType.WALL) {
                neighbors.add(p);
            }
        }

        return neighbors;
    }

    /**
     * Возвращает вес клетки, который используется для расчета стоимости пути.
     *
     * @param maze лабиринт
     * @param cell клетка, для которой необходимо получить вес
     * @return вес клетки
     */
    protected int getCellWeight(Maze maze, Point cell) {
        return maze.getCell(cell.x(), cell.y()).getWeight();
    }

    /**
     * Рассчитывает эвристическое расстояние между двумя клетками с использованием
     * манхэттенского расстояния (разница по оси X + разница по оси Y).
     *
     * @param a первая клетка
     * @param b вторая клетка
     * @return эвристическое расстояние между клетками
     */
    protected double heuristic(Point a, Point b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

    /**
     * Проверяет, находятся ли точки старта и финиша в пределах лабиринта.
     *
     * @param maze лабиринт
     * @param start стартовая точка
     * @param end конечная точка
     * @throws IllegalArgumentException если хотя бы одна из точек выходит за пределы лабиринта
     */
    protected void validatePoints(Maze maze, Point start, Point end) {
        if (!isInBounds(maze, start) || !isInBounds(maze, end)) {
            throw new IllegalArgumentException("Start or end point is out of bounds");
        }
    }

    /**
     * Восстанавливает путь от конечной точки до стартовой, используя карту предков,
     * которая хранит информацию о том, с какой клетки была достигнута каждая клетка.
     *
     * @param cameFrom карта предков, которая хранит информацию о пути
     * @param start стартовая точка
     * @param end конечная точка
     * @return восстановленный путь от старта до финиша, если путь найден, {@code Optional.empty()} если нет
     */
    protected Optional<Path> reconstructPath(Map<Point, Point> cameFrom, Point start, Point end) {
        if (!cameFrom.containsKey(end) && !end.equals(start)) {
            return Optional.empty();
        }

        Stack<Point> stack = new Stack<>();
        Point current = end;

        while (current != null && !current.equals(start)) {
            stack.push(current);
            current = cameFrom.get(current);
        }
        stack.push(start);

        Collections.reverse(stack);
        return Optional.of(new Path(stack));
    }

    /**
     * Отметить клетки пути в лабиринте как проход (CellType.ROAD).
     *
     * @param maze лабиринт
     * @param path найденный путь
     */
    protected void markPath(Maze maze, Path path) {
        for (Point p : path.points()) {
            if (maze.getCell(p.x(), p.y()) != CellType.WALL) {
                maze.setCell(p.x(), p.y(), CellType.ROAD);
            }
        }
    }

    /**
     * Расслабляет ребро, то есть обновляет расстояние до клетки, если найден более короткий путь.
     * Если новое расстояние меньше текущего, обновляем стоимость и сохраняем информацию о предке.
     *
     * @param maze лабиринт
     * @param from начальная клетка
     * @param to конечная клетка
     * @param distance карта расстояний до клеток
     * @param cameFrom карта предков
     * @return {@code true}, если расстояние было обновлено, иначе {@code false}
     */
    protected boolean relaxEdge(Maze maze,
                                Point from,
                                Point to,
                                Map<Point, Integer> distance,
                                Map<Point, Point> cameFrom) {

        int newCost = distance.get(from) + getCellWeight(maze, to);
        if (newCost < distance.getOrDefault(to, Integer.MAX_VALUE)) {
            distance.put(to, newCost);
            cameFrom.put(to, from);
            return true;
        }
        return false;
    }

    /**
     * Возвращает список всех доступных клеток лабиринта (не стен).
     *
     * @param maze лабиринт
     * @return список всех клеток, которые не являются стенами
     */
    protected List<Point> getAllAccessibleCells(Maze maze) {
        List<Point> cells = new ArrayList<>();
        for (int x = 0; x < maze.getHeight(); x++) {
            for (int y = 0; y < maze.getWidth(); y++) {
                if (maze.getCell(x, y) != CellType.WALL) {
                    cells.add(new Point(x, y));
                }
            }
        }
        return cells;
    }

    /**
     * Инвертирует координаты.
     *
     * @param point точка
     * @return точка с инвертированными коородинатами
     */
    protected Point swapCoordinates(Point point) {
        return new Point(point.y(), point.x());
    }

}
