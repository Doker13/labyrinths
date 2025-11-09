package academy.maze.model;

import java.util.Deque;

/**
 * Путь в лабиринте. Первой точкой является стартовая, последней — финишная.
 *
 * @param points координаты точек пути.
 */
public record Path(Deque<Point> points) {}
