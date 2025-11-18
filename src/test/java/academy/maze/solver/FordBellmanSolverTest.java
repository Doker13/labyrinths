package academy.maze.solver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import academy.maze.model.CellType;
import academy.maze.model.Maze;
import academy.maze.model.Point;
import academy.maze.util.MazeAdapter;
import academy.maze.util.MazeIO;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class FordBellmanSolverTest {

    Solver solver = new FordBellmanSolver();
    private static Map<String, String> mazes;
    private static Map<String, String> solvedMazes;

    @BeforeAll
    public static void init() {
        mazes = new HashMap<>();
        solvedMazes = new HashMap<>();
        String resourcePath = "solve_cases";

        try {
            Path baseDirPath = Paths.get(Objects.requireNonNull(
                            FordBellmanSolverTest.class.getClassLoader().getResource(resourcePath))
                    .toURI());

            Path solvedDirPath = baseDirPath.resolve("solved");
            if (Files.exists(solvedDirPath) && Files.isDirectory(solvedDirPath)) {
                try (var files = Files.list(solvedDirPath)) {
                    for (Path solvedFile : files.filter(Files::isRegularFile).toList()) {
                        String key = solvedFile.getFileName().toString().replace(".txt", "");
                        solvedMazes.put(key, MazeIO.readFromFile(solvedFile.toString()));
                    }
                }
            }

            Path rawDirPath = baseDirPath.resolve("raw");
            if (Files.exists(rawDirPath) && Files.isDirectory(rawDirPath)) {
                try (var files = Files.list(rawDirPath)) {
                    for (Path rawFile : files.filter(Files::isRegularFile).toList()) {
                        String key = rawFile.getFileName().toString().replace(".txt", "");
                        mazes.put(key, MazeIO.readFromFile(rawFile.toString()));
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @DisplayName("Решение лабиринта 4x5")
    void testSolveMaze4x5() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("4x5"));
        Point start = new Point(1, 1);
        Point end = new Point(1, 2);

        Optional<academy.maze.model.Path> path = solver.solve(maze, start, end);
        if (path.isEmpty()) fail("Путь не найден");
        assertEquals(solvedMazes.get("4x5"), MazeAdapter.mazeToAscii(maze, path.get()));
    }

    @Test
    @DisplayName("Решение лабиринта 5x7")
    void testSolveMaze5x7() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("5x7"));
        Point start = new Point(2, 1);
        Point end = new Point(2, 5);

        Optional<academy.maze.model.Path> path = solver.solve(maze, start, end);
        if (path.isEmpty()) fail("Путь не найден");
        assertEquals(solvedMazes.get("5x7"), MazeAdapter.mazeToAscii(maze, path.get()));
    }

    @Test
    @DisplayName("Решение лабиринта 6x6")
    void testSolveMaze6x6() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("6x6"));
        Point start = new Point(1, 3);
        Point end = new Point(3, 3);

        Optional<academy.maze.model.Path> path = solver.solve(maze, start, end);
        if (path.isEmpty()) fail("Путь не найден");
        assertEquals(solvedMazes.get("6x6"), MazeAdapter.mazeToAscii(maze, path.get()));
    }

    @Test
    @DisplayName("Решение лабиринта 25x25")
    void testSolveMaze25x25() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("25x25"));
        Point start = new Point(1, 1);
        Point end = new Point(23, 23);

        Optional<academy.maze.model.Path> path = solver.solve(maze, start, end);
        if (path.isEmpty()) fail("Путь не найден");
        assertEquals(solvedMazes.get("25x25"), MazeAdapter.mazeToAscii(maze, path.get()));
    }

    @Test
    @DisplayName("Решение лабиринта 50x50")
    void testSolveMaze50x50() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("50x50"));
        Point start = new Point(1, 1);
        Point end = new Point(47, 47);

        Optional<academy.maze.model.Path> path = solver.solve(maze, start, end);
        if (path.isEmpty()) fail("Путь не найден");
        assertEquals(solvedMazes.get("50x50"), MazeAdapter.mazeToAscii(maze, path.get()));
    }

    @Test
    @DisplayName("Решение поврежденного лабиринта 6x6-corrupted — путь не найден")
    void testSolveCorruptedMaze6x6() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("6x6-corrupted"));
        Point start = new Point(1, 3);
        Point end = new Point(3, 3);

        Optional<academy.maze.model.Path> result = solver.solve(maze, start, end);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Ошибка при старте за пределами лабиринта")
    void testStartPointOutOfBounds() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("4x5"));
        Point start = new Point(-1, 0);
        Point end = new Point(1, 1);

        Exception ex = assertThrows(IllegalArgumentException.class, () -> solver.solve(maze, start, end));
        assertEquals("Start or end point is out of bounds", ex.getMessage());
    }

    @Test
    @DisplayName("Ошибка при финише за пределами лабиринта")
    void testEndPointOutOfBounds() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("4x5"));
        Point start = new Point(1, 1);
        Point end = new Point(10, 10);

        Exception ex = assertThrows(IllegalArgumentException.class, () -> solver.solve(maze, start, end));
        assertEquals("Start or end point is out of bounds", ex.getMessage());
    }

    @Test
    @DisplayName("Проверка, что лабиринт не модифицируется при отсутствии пути")
    void testNoPathFound() {
        Maze maze = MazeAdapter.asciiToMaze(mazes.get("6x6"));
        maze.setCell(1, 2, CellType.WALL);
        maze.setCell(2, 1, CellType.WALL);
        maze.setCell(0, 1, CellType.WALL);
        maze.setCell(1, 0, CellType.WALL);

        Point start = new Point(1, 1);
        Point end = new Point(3, 3);

        Optional<academy.maze.model.Path> result = solver.solve(maze, start, end);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Проверка восстановления пути")
    void testReconstructPath() {
        DijkstraSolver solverImpl = new DijkstraSolver();
        Map<Point, Point> cameFrom = new HashMap<>();

        Point start = new Point(0, 0);
        Point mid = new Point(0, 1);
        Point end = new Point(0, 2);

        cameFrom.put(mid, start);
        cameFrom.put(end, mid);

        Optional<academy.maze.model.Path> path = solverImpl.reconstructPath(cameFrom, start, end);

        assertTrue(path.isPresent());

        List<Point> expected = List.of(start, mid, end);
        List<Point> actual = new ArrayList<>(path.get().points());

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Проверка эвристической функции")
    void testHeuristicCalculation() {
        DijkstraSolver solverImpl = new DijkstraSolver();
        Point a = new Point(0, 0);
        Point b = new Point(3, 4);

        double distance = solverImpl.heuristic(a, b);
        assertEquals(7.0, distance);
    }
}
