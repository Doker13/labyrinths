package academy.command;

import academy.maze.generator.GeneratorType;
import academy.maze.model.Maze;
import academy.maze.service.MazeGenerateService;
import academy.maze.service.MazeOutputService;
import academy.maze.service.MazeRendererService;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "generate", description = "Generate a maze with specified algorithm and dimensions.")
public class GenerateCommand implements Runnable {

    private final MazeGenerateService generator = new MazeGenerateService();
    private final MazeRendererService renderer = new MazeRendererService();
    private final MazeOutputService outputService = new MazeOutputService();

    @Option(
            names = {"-a", "--algorithm"},
            required = true,
            description = "Generation algorithm (Available: DFS, Prim, HuntKill)")
    private GeneratorType algorithm;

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
        try {
            Maze maze = generator.generate(
                algorithm,
                width + 2,
                height + 2,
                !isRandomPassageType,
                cutWalls
            );
            String result = renderer.render(maze, null, isUnicode);
            outputService.output(result, outputFile);
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
        }
    }
}
