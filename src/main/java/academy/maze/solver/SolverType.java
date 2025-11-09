package academy.maze.solver;

/**
 * Класс {@code SolverType} определяет набор алгоритмов для решения лабиринта.
 *
 * <p>Используется в {@code SolverFactory} в качестве параметра.</p>
 */
public enum SolverType {
    DIJKSTRA,
    FORDBELLMAN,
    ASTAR
}
