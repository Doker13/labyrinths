package academy.maze.generator;

/**
 * Класс {@code GeneratorType} определяет набор алгоритмов для генерации лабиринта.
 *
 * <p>Используется в {@code GeneratorFactory} в качестве параметра.</p>
 */
public enum GeneratorType {
    DFS,
    HUNTKILL,
    PRIM
}
