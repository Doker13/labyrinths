package academy.maze.generator;

import academy.maze.model.Maze;
import academy.maze.model.Point;
import java.util.List;
import java.util.Random;

/**
 * Класс {@code HuntKillGenerator} реализует генератор лабиринта с использованием алгоритма "Hunt & Kill".
 *
 * <p>Алгоритм поочередно ищет непосещенные клетки и соединяет их с уже посещенными, создавая проходы.</p>
 */
public class HuntKillGenerator extends AbstractGenerator {

    protected HuntKillGenerator(Random random) {
        super(random);
    }

    protected HuntKillGenerator(Random random, boolean isRandomPassageType) {
        super(random, isRandomPassageType);
    }

    /**
     * Генерирует лабиринт алгоритмом Hunt & Kill.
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
        Point current = getRandomStartPoint(width, height);
        visited[current.x()][current.y()] = true;
        maze.setCell(current.x(), current.y(), getPassageType());
        do {
            current = kill(maze, visited, current);
            current = hunt(maze, visited);
        } while (current != null);
        return maze;
    }

    /**
     * Этап "Kill": прокладывает путь до тех пор, пока не встретит клетку, не имеющую непосещенных соседей.
     *
     * @param maze лабиринт
     * @param visited массив посещенных клеток
     * @param start начальная клетка
     * @return клетка, с которой завершен этап "Kill"
     */
    private Point kill(Maze maze, boolean[][] visited, Point start) {
        Point current = start;
        while (true) {
            List<Point> unvisitedNeighbors = getUnvisitedNeighbors(maze, current, visited);
            unvisitedNeighbors.removeIf(p -> !isInBounds(maze, p));
            if (unvisitedNeighbors.isEmpty()) {
                return current;
            }
            Point next = getRandomNeighbor(unvisitedNeighbors);
            createPassage(maze, current, next);
            visited[next.x()][next.y()] = true;
            maze.setCell(next.x(), next.y(), getPassageType());
            current = next;
        }
    }

    /**
     * Этап "Hunt": ищет непосещенную клетку, которая имеет хотя бы одного посещенного соседа.
     *
     * @param maze лабиринт
     * @param visited массив посещенных клеток
     * @return найденную клетку для продолжения генерации или {@code null}, если такой клетки нет
     */
    private Point hunt(Maze maze, boolean[][] visited) {
        for (int x = 1; x < maze.getHeight(); x += 2) {
            for (int y = 1; y < maze.getWidth(); y += 2) {
                Point cell = new Point(x, y);
                if (!visited[x][y] && isInBounds(maze, cell)) {
                    List<Point> visitedNeighbors = getVisitedNeighbors(maze, cell, visited);
                    visitedNeighbors.removeIf(p -> !isInBounds(maze, p));
                    if (!visitedNeighbors.isEmpty()) {
                        Point neighbor = getRandomNeighbor(visitedNeighbors);
                        createPassage(maze, cell, neighbor);
                        visited[x][y] = true;
                        maze.setCell(x, y, getPassageType());
                        return cell;
                    }
                }
            }
        }
        return null;
    }
}
