package academy.maze.solver;

/** Класс {@code SolverFactory} является фабрикой для {@code Solver} */
public class SolverFactory {

    /**
     * Фабричный метод.
     *
     * @param type тип решателя лабиринта
     * @return решатель лабиринта
     */
    public static Solver createSolver(SolverType type) {
        return switch (type) {
            case DIJKSTRA -> new DijkstraSolver();
            case ASTAR -> new AStarSolver();
            case FORDBELLMAN -> new FordBellmanSolver();
        };
    }
}
