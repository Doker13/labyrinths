package academy.maze.generator;

import academy.maze.model.Maze;

/** Генератор лабиринта */
public interface Generator {

    /**
     * Генерирует лабиринт.
     *
     * @param width ширина лабиринта.
     * @param height высота лабиринта.
     * @return лабиринт
     */
    Maze generate(int width, int height);
}
