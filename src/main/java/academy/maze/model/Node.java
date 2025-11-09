package academy.maze.model;

/**
 * Узел лабиринта с указанием веса.
 *
 * @param point координаты точки.
 * @param cost вес точки.
 */
public record Node(Point point, int cost) { }
