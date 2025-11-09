package academy.maze.model;

import java.util.Random;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MazeTest {

    private Maze maze;

    @BeforeEach
    void setUp() {
        maze = new Maze(5, 5);
    }

    @Test
    @DisplayName("Инициализация лабиринта")
    void testInitializeMaze() {
        for (int i = 0; i < maze.getHeight(); i++) {
            for (int j = 0; j < maze.getWidth(); j++) {
                assertEquals(CellType.WALL, maze.getCell(i, j));
            }
        }
    }

    @Test
    @DisplayName("Глубокое копирование")
    void testDeepCopy() {
        maze.setCell(2, 2, CellType.ROAD);
        Maze copy = maze.deepCopy();
        assertEquals(CellType.ROAD, copy.getCell(2, 2));
        maze.setCell(2, 2, CellType.WALL);
        assertEquals(CellType.ROAD, copy.getCell(2, 2));
    }

    @Test
    @DisplayName("Прорубание стен")
    void testCutRandomWalls() {
        Random random = new Random(1);
        Maze cutMaze = maze.cutRandomWalls(random, 3);
        int roads = 0;
        for (int i = 0; i < cutMaze.getHeight(); i++) {
            for (int j = 0; j < cutMaze.getWidth(); j++) {
                if (cutMaze.getCell(i, j) == CellType.ROAD) {
                    roads++;
                }
            }
        }
        assertEquals(3, roads);
        for (int i = 0; i < maze.getHeight(); i++) {
            for (int j = 0; j < maze.getWidth(); j++) {
                assertEquals(CellType.WALL, maze.getCell(i, j));
            }
        }
    }

    @Test
    @DisplayName("Недостаточно стен для прорубания")
    void testCutRandomWallsNotEnoughWalls() {
        Maze smallMaze = new Maze(2, 2);
        Random random = new Random(1);
        Exception ex = assertThrows(IllegalStateException.class,
            () -> smallMaze.cutRandomWalls(random, 1));
        assertTrue(ex.getMessage().contains("Not enough walls"));
    }

    @Test
    @DisplayName("Невозможно прорубить нужное количество стен")
    void testCutRandomWallsUnableToCutEnoughWalls() {
        Random random = new Random(1);
        Maze maze = new Maze(3, 3);
        Exception ex = assertThrows(IllegalStateException.class,
            () -> maze.cutRandomWalls(random, 5));
        assertTrue(ex.getMessage().contains("Unable to cut through enough walls"));
    }

    @Test
    @DisplayName("Корректность соседей")
    void testHasValidNeighbours() {
        Random random = new Random(1);
        assertDoesNotThrow(() -> maze.cutRandomWalls(random, 1));
    }

    @Test
    @DisplayName("Ячейка с одним соседом — невалидная (false)")
    void testOneNeighbourInvalid() {
        Maze maze = new Maze(4, 4);
        maze.setCell(1, 1, CellType.ROAD);
        Random random = new Random(1);
        Exception ex = assertThrows(IllegalStateException.class,
            () -> maze.cutRandomWalls(random, 1));
        assertTrue(ex.getMessage().contains("Not enough walls"));
    }

    @Test
    @DisplayName("Ячейка в центре с четырьмя стенами")
    void testCenterCellValid() {
        Maze maze = new Maze(5, 5);
        Random random = new Random(1);
        assertDoesNotThrow(() -> maze.cutRandomWalls(random, 1));
    }

    @Test
    @DisplayName("Четная ширина и высота")
    void testEvenDimensionsLastCellInvalid() {
        Maze maze = new Maze(4, 4);
        Random random = new Random(1);
        Exception ex = assertThrows(IllegalStateException.class,
            () -> maze.cutRandomWalls(random, 2));
        assertTrue(ex.getMessage().contains("Unable to cut through enough walls"));
    }

    @Test
    @DisplayName("Нечетная ширина и высота")
    void testOddDimensionsMiddleCellsValid() {
        Maze maze = new Maze(5, 5);
        Random random = new Random(1);
        assertDoesNotThrow(() -> maze.cutRandomWalls(random, 2));
    }
}
