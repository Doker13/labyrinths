package academy.maze.model;

import java.util.Stack;

/**
 * Путь в лабиринте. Первой точкой является стартовая, последней — финишная.
 *
 * @param points координаты точек пути.
 */
public record Path(Stack<Point> points) {}
