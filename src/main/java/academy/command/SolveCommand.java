package academy.command;

import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import academy.maze.solver.Solver;
import academy.maze.solver.SolverFactory;
import academy.maze.solver.SolverType;
import academy.maze.util.MazeAdapter;
import academy.maze.util.MazeIO;
import java.io.IOException;
import java.util.Random;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "solve", description = "Solve a maze with specified algorithm and points.")
public class SolveCommand implements Runnable {

    @Option(
            names = {"-a", "--algorithm"},
            required = true,
            description = "Solving algorithm (Available: AStar, Dijkstra, FordBellman)")
    private String algorithm;

    @Option(
            names = {"-f", "--file"},
            required = true,
            description = "Path to maze file")
    private String inputFile;

    @Option(
            names = {"-s", "--start"},
            required = true,
            description = "Start coordinates")
    private String startStr;

    @Option(
            names = {"-e", "--end"},
            required = true,
            description = "End coordinates")
    private String endStr;

    @Option(
            names = {"-o", "--output"},
            description = "Output file for solved maze")
    private String outputFile;

    @Option(
            names = {"-u", "--unicode"},
            description = "Print or save output in Unicode symbols")
    private boolean isUnicode;

    @Option(
            names = {"-c", "--cut"},
            description =
                    "Cut a given number of walls in a maze, making the maze imperfect (Ignored if the number is too large for the maze)")
    private Integer cutWalls;

    @Override
    public void run() {
        Solver mazeSolver;
        Maze maze;
        String inputMazeString;
        String outputMazeString;
        Path path;

        try {
            inputMazeString = MazeIO.readFromFile(inputFile);
        } catch (IOException e) {
            System.err.println("Error reading maze file: " + e.getMessage());
            return;
        }

        try {
            if (inputMazeString.contains("#") && !inputMazeString.contains("█")) {
                maze = MazeAdapter.asciiToMaze(inputMazeString);
            } else {
                maze = MazeAdapter.unicodeToMaze(inputMazeString);
            }
        } catch (Exception e) {
            System.err.println("Error parsing maze: " + e.getMessage());
            return;
        }

        try {
            mazeSolver = SolverFactory.createSolver(
                    SolverType.valueOf(algorithm.trim().toUpperCase()));
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid algorithm: " + algorithm + " (Available: AStar, Dijkstra, FordBellman)");
            return;
        }

        if (cutWalls != null) {
            try {
                maze = maze.cutRandomWalls(new Random(), cutWalls);
            } catch (IllegalStateException e) {
                System.err.println("Unable to cut walls: " + e.getMessage());
            }
        }

        try {
            path = mazeSolver
                    .solve(maze, parseCoordinates(startStr), parseCoordinates(endStr))
                    .orElseThrow(() -> new RuntimeException("Path not find"));
        } catch (Exception e) {
            System.err.println("Unable to solve maze: " + e.getMessage());
            return;
        }

        try {
            if (isUnicode) {
                outputMazeString = MazeAdapter.mazeToUnicode(maze, path);
            } else {
                outputMazeString = MazeAdapter.mazeToAscii(maze, path);
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Unable to convert generated maze to string: " + e.getMessage());
            return;
        }

        if (outputFile == null) {
            MazeIO.printMaze(outputMazeString);
        } else {
            try {
                MazeIO.saveToFile(outputMazeString, outputFile);
                System.out.println("File saved: " + outputFile);
            } catch (IOException e) {
                System.err.println("Error saving to file: " + e.getMessage());
                return;
            } catch (IllegalArgumentException e) {
                System.err.println("Bad filename: " + e.getMessage());
                return;
            }
        }
    }

    public Point parseCoordinates(String coordinateStr) {
        String regex = "^\\d+,\\d+$";

        if (!coordinateStr.matches(regex)) {
            throw new IllegalArgumentException("Invalid coordinate format. Expected format: x,y");
        }

        String[] parts = coordinateStr.split(",");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid coordinate format. Expected exactly two numbers");
        }

        try {
            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            return new Point(x, y);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid coordinate values. Both x and y should be integers", e);
        }
    }
}
