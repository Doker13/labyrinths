package academy.maze.model;

/**
 * Ребро между двумя точками.
 *
 * @param first координаты первой точки.
 * @param second координаты второй точки.
 */
public record Edge(Point first, Point second) {}
