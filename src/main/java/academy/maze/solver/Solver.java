package academy.maze.solver;

import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import java.util.Optional;

/** Решатель лабиринта */
public interface Solver {

    /**
     * Решает лабиринт.
     *
     * @param maze лабиринт.
     * @param start начальная точка.
     * @param end конечная точка.
     * @return путь в лабиринте.
     */
    Optional<Path> solve(Maze maze, Point start, Point end);
}
