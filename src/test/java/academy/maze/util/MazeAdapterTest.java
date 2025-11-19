package academy.maze.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.maze.model.CellType;
import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.model.Point;
import java.util.ArrayDeque;
import java.util.Deque;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MazeAdapterTest {

    @Test
    @DisplayName("Преобразование лабиринта в ASCII и обратно")
    void testAsciiConversion() {
        Maze maze = new Maze(3, 3);
        maze.setCell(1, 1, CellType.COIN);

        String ascii = MazeAdapter.mazeToAscii(maze);
        assertTrue(ascii.contains("+"));

        Maze restored = MazeAdapter.asciiToMaze(ascii);
        assertEquals(CellType.COIN, restored.getCell(1, 1));
    }

    @Test
    @DisplayName("Преобразование лабиринта в Unicode и обратно")
    void testUnicodeConversion() {
        Maze maze = new Maze(3, 3);
        maze.setCell(1, 1, CellType.COIN);

        String unicode = MazeAdapter.mazeToUnicode(maze);
        assertTrue(unicode.contains("●"));

        Maze restored = MazeAdapter.unicodeToMaze(unicode);
        assertEquals(CellType.COIN, restored.getCell(1, 1));
    }

    @Test
    @DisplayName("Преобразование лабиринта с путем в ASCII")
    void testAsciiWithPath() {
        Maze maze = new Maze(3, 3);
        maze.setCell(1, 1, CellType.ROAD);
        maze.setCell(1, 2, CellType.ROAD);

        Deque<Point> pathPoints = new ArrayDeque<>();
        pathPoints.add(new Point(1, 1));
        pathPoints.add(new Point(2, 1));

        Path path = new Path(pathPoints);
        String ascii = MazeAdapter.mazeToAscii(maze, path);

        assertTrue(ascii.contains("O"));
        assertTrue(ascii.contains("X"));
    }

    @Test
    @DisplayName("Преобразование лабиринта с путем в Unicode")
    void testUnicodeWithPath() {
        Maze maze = new Maze(3, 3);
        maze.setCell(1, 1, CellType.ROAD);
        maze.setCell(1, 2, CellType.ROAD);

        Deque<Point> pathPoints = new ArrayDeque<>();
        pathPoints.add(new Point(1, 1));
        pathPoints.add(new Point(2, 1));

        Path path = new Path(pathPoints);
        String unicode = MazeAdapter.mazeToUnicode(maze, path);

        assertTrue(unicode.contains("O"));
        assertTrue(unicode.contains("X"));
    }

    @Test
    @DisplayName("Преобразование лабиринта с пустым путем")
    void testEmptyPath() {
        Maze maze = new Maze(3, 3);
        maze.setCell(1, 1, CellType.ROAD);

        Path emptyPath = new Path(new ArrayDeque<>());
        String ascii = MazeAdapter.mazeToAscii(maze, emptyPath);

        assertFalse(ascii.contains("O"));
        assertFalse(ascii.contains("X"));
    }

    @Test
    @DisplayName("Путь пересекает стену — выбрасывается исключение")
    void testPathIntersectsWall() {
        Maze maze = new Maze(3, 3);
        Deque<Point> points = new ArrayDeque<>();
        points.add(new Point(1, 1));
        Path path = new Path(points);

        assertThrows(IllegalArgumentException.class, () -> MazeAdapter.mazeToAscii(maze, path));
    }

    @Test
    @DisplayName("Некорректный символ при парсинге ASCII — выбрасывается исключение")
    void testUnexpectedSymbolAscii() {
        String str = "###\n#a#\n###";
        assertThrows(IllegalArgumentException.class, () -> MazeAdapter.asciiToMaze(str));
    }

    @Test
    @DisplayName("Поврежденная структура лабиринта — выбрасывается исключение")
    void testCorruptedMazeStructure() {
        String str = "###\n##\n###";
        assertThrows(IllegalArgumentException.class, () -> MazeAdapter.asciiToMaze(str));
    }

    @Test
    @DisplayName("Повреждены внешние стены — выбрасывается исключение")
    void testInvalidOuterWalls() {
        String str = "# #\n# #\n###";
        assertThrows(IllegalArgumentException.class, () -> MazeAdapter.asciiToMaze(str));
    }

    @Test
    @DisplayName("Корректное чтение и запись квадратного лабиринта")
    void testValidOuterWalls() {
        String str = "###\n# #\n###";
        Maze maze = MazeAdapter.asciiToMaze(str);
        String backToAscii = MazeAdapter.mazeToAscii(maze);
        assertEquals(str + "\n", backToAscii);
    }
}
