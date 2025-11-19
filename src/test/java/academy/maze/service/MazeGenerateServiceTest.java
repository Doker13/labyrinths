package academy.maze.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import academy.maze.generator.GeneratorType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class MazeGenerateServiceTest {

    private final MazeGenerateService mazeGenerateService = new MazeGenerateService();

    @Test
    @DisplayName("Попытка генерации лабиринта размером 1x1 должна привести к исключению")
    void testGenerateInvalidSize1x1() {
        RuntimeException exception = assertThrows(
                RuntimeException.class, () -> mazeGenerateService.generate(GeneratorType.DFS, -1, -1, false, 0));
        assertEquals(
                "Unable to generate maze: Width and height of the maze must be at least 1", exception.getMessage());
    }

    @Test
    @DisplayName("Попытка генерации лабиринта размером 2x2 должна привести к исключению")
    void testGenerateInvalidSize2x2() {
        RuntimeException exception = assertThrows(
                RuntimeException.class, () -> mazeGenerateService.generate(GeneratorType.DFS, 0, 0, false, 0));
        assertEquals(
                "Unable to generate maze: Width and height of the maze must be at least 1", exception.getMessage());
    }
}
