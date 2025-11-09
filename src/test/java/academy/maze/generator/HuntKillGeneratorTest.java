package academy.maze.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import academy.maze.model.Maze;
import academy.maze.util.MazeAdapter;
import academy.maze.util.MazeIO;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class HuntKillGeneratorTest {

    Generator generator = new HuntKillGenerator(new Random(1));
    private static Map<String, String> mazes;

    @BeforeAll
    public static void init() {
        mazes = new HashMap<>();

        String resourcePath = "generate_cases/hunt_kill";

        try {
            Path dirPath = Paths.get(Objects.requireNonNull(
                            HuntKillGenerator.class.getClassLoader().getResource(resourcePath))
                    .toURI());

            try (var files = Files.list(dirPath)) {
                List<String> mazeFiles = files.filter(Files::isRegularFile)
                        .map(Path::getFileName)
                        .map(Path::toString)
                        .toList();

                for (String mazeFile : mazeFiles) {
                    Path filePath = dirPath.resolve(mazeFile);
                    mazes.put(mazeFile.replaceAll(".txt", ""), MazeIO.readFromFile(filePath.toString()));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    @DisplayName("Генерация лабиринта размером 4x4")
    void testGenerateMaze4x4() {
        Maze maze = generator.generate(4, 4);
        assertEquals(mazes.get("4x4"), MazeAdapter.mazeToAscii(maze));
    }

    @Test
    @DisplayName("Генерация лабиринта размером 3x3")
    void testGenerateMaze3x3() {
        Maze maze = generator.generate(3, 3);
        assertEquals(mazes.get("3x3"), MazeAdapter.mazeToAscii(maze));
    }

    @Test
    @DisplayName("Генерация лабиринта размером 6x3")
    void testGenerateMaze6x3() {
        Maze maze = generator.generate(6, 3);
        assertEquals(mazes.get("6x3"), MazeAdapter.mazeToAscii(maze));
    }

    @Test
    @DisplayName("Генерация лабиринта размером 5x4")
    void testGenerateMaze5x4() {
        Maze maze = generator.generate(5, 4);
        assertEquals(mazes.get("5x4"), MazeAdapter.mazeToAscii(maze));
    }

    @Test
    @DisplayName("Генерация лабиринта размером 3x6")
    void testGenerateMaze3x6() {
        Maze maze = generator.generate(3, 6);
        assertEquals(mazes.get("3x6"), MazeAdapter.mazeToAscii(maze));
    }

    @Test
    @DisplayName("Генерация лабиринта размером 6x6")
    void testGenerateMaze6x6() {
        Maze maze = generator.generate(6, 6);
        assertEquals(mazes.get("6x6"), MazeAdapter.mazeToAscii(maze));
    }

    @Test
    @DisplayName("Генерация лабиринта размером 4x5")
    void testGenerateMaze4x5() {
        Maze maze = generator.generate(4, 5);
        assertEquals(mazes.get("4x5"), MazeAdapter.mazeToAscii(maze));
    }

    @Test
    @DisplayName("Генерация лабиринта размером 5x5")
    void testGenerateMaze5x5() {
        Maze maze = generator.generate(5, 5);
        assertEquals(mazes.get("5x5"), MazeAdapter.mazeToAscii(maze));
    }

    @Test
    @DisplayName("Генерация лабиринта размером 25x25")
    void testGenerateMaze25x25() {
        Maze maze = generator.generate(25, 25);
        assertEquals(mazes.get("25x25"), MazeAdapter.mazeToAscii(maze));
        assertEquals(25, maze.getHeight());
        assertEquals(25, maze.getWidth());
    }

    @Test
    @DisplayName("Генерация лабиринта размером 50x50")
    void testGeneratedMaze50x50() {
        Maze maze = generator.generate(50, 50);
        assertEquals(mazes.get("50x50"), MazeAdapter.mazeToAscii(maze));
        assertEquals(50, maze.getHeight());
        assertEquals(50, maze.getWidth());
    }

    @Test
    @DisplayName("Попытка генерации лабиринта размером 1x1 должна привести к исключению")
    void testGenerateInvalidSize1x1() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> generator.generate(1, 1));
        assertEquals("Width and height of the maze must be at least 1", exception.getMessage());
    }

    @Test
    @DisplayName("Попытка генерации лабиринта размером 2x2 должна привести к исключению")
    void testGenerateInvalidSize2x2() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> generator.generate(2, 2));
        assertEquals("Width and height of the maze must be at least 1", exception.getMessage());
    }
}
