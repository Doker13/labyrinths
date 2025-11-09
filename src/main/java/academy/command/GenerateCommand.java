package academy.command;

import academy.maze.generator.Generator;
import academy.maze.generator.GeneratorFactory;
import academy.maze.generator.GeneratorType;
import academy.maze.model.Maze;
import academy.maze.util.MazeAdapter;
import academy.maze.util.MazeIO;
import java.io.IOException;
import java.util.Random;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "generate", description = "Generate a maze with specified algorithm and dimensions.")
public class GenerateCommand implements Runnable {

    @Option(
            names = {"-a", "--algorithm"},
            required = true,
            description = "Generation algorithm (Available: DFS, Prim, HuntKill)")
    private String algorithm;

    @Option(
            names = {"-w", "--width"},
            required = true,
            description = "Maze width")
    private int width;

    @Option(
            names = {"-h", "--height"},
            required = true,
            description = "Maze height")
    private int height;

    @Option(
            names = {"-o", "--output"},
            description = "Output path name")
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

    @Option(
            names = {"-n", "--no_random_passage"},
            description = "When this flag is set, coins and swamps will not appear in the maze")
    private boolean isRandomPassageType;

    @Override
    public void run() {
        Generator mazeGenerator;
        Maze maze;
        String mazeString;

        try {
            mazeGenerator = GeneratorFactory.createGenerator(
                    GeneratorType.valueOf(algorithm.trim().toUpperCase()), !isRandomPassageType);
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid algorithm: " + algorithm + " (Available: DFS, Prim, HuntKill)");
            return;
        }

        try {
            maze = mazeGenerator.generate(width + 2, height + 2);
        } catch (IllegalArgumentException e) {
            System.err.println("Unable to generate maze: " + e.getMessage());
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
            if (isUnicode) {
                mazeString = MazeAdapter.mazeToUnicode(maze);
            } else {
                mazeString = MazeAdapter.mazeToAscii(maze);
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Unable to convert generated maze to string: " + e.getMessage());
            return;
        }

        if (outputFile == null) {
            MazeIO.printMaze(mazeString);
        } else {
            try {
                MazeIO.saveToFile(mazeString, outputFile);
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
}
