package academy.command;

import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import academy.maze.service.MazeLoaderService;
import academy.maze.service.MazeOutputService;
import academy.maze.service.MazeRendererService;
import academy.maze.service.MazeSolveService;
import academy.maze.solver.SolverType;
import academy.maze.util.PointConverter;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "solve", description = "Solve a maze with specified algorithm and points.")
public class SolveCommand implements Runnable {

    private final MazeLoaderService loader = new MazeLoaderService();
    private final MazeSolveService solver = new MazeSolveService();
    private final MazeRendererService renderer = new MazeRendererService();
    private final MazeOutputService outputService = new MazeOutputService();

    @Option(
            names = {"-a", "--algorithm"},
            required = true,
            description = "Solving algorithm (Available: AStar, Dijkstra, FordBellman)")
    private SolverType algorithm;

    @Option(
            names = {"-f", "--file"},
            required = true,
            description = "Path to maze file")
    private String inputFile;

    @Option(
            names = {"-s", "--start"},
            required = true,
            description = "Start coordinates",
            converter = PointConverter.class)
    private Point start;

    @Option(
            names = {"-e", "--end"},
            required = true,
            description = "End coordinates",
            converter = PointConverter.class)
    private Point end;

    @Option(
            names = {"-o", "--output"},
            description = "Output file for solved maze")
    private String outputFile;

    @Option(
            names = {"-u", "--unicode"},
            description = "Print or save output in Unicode symbols")
    private boolean isUnicode;

    @Override
    public void run() {
        try {
            Maze maze = loader.loadFromFile(inputFile);
            Path path = solver.solve(maze, algorithm, start, end);
            String result = renderer.render(maze, path, isUnicode);
            outputService.output(result, outputFile);
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
        }
    }
}
