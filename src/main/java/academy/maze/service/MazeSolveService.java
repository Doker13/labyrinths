package academy.maze.service;

import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import academy.maze.solver.Solver;
import academy.maze.solver.SolverFactory;
import academy.maze.solver.SolverType;

public class MazeSolveService {

    public Path solve(Maze maze, SolverType algorithm, Point start, Point end) {

        Solver solver = SolverFactory.createSolver(algorithm);

        try {
            return solver.solve(maze, start, end)
                .orElseThrow(() -> new RuntimeException("Path not find"));
        } catch (Exception e) {
            throw new RuntimeException("Unable to solve maze: " + e.getMessage());
        }
    }
}
