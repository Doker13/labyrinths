package academy.maze.generator;

import java.util.Random;

/** Класс {@code GeneratorFactory} является фабрикой для {@code Generator} */
public class GeneratorFactory {

    /**
     * Фабричный метод.
     *
     * @param type тип генератора лабиринта
     * @return генератор лабиринта
     */
    public static Generator createGenerator(GeneratorType type) {
        Random random = new Random();

        return switch (type) {
            case DFS -> new DFSGenerator(random);
            case HUNTKILL -> new HuntKillGenerator(random);
            case PRIM -> new PrimGenerator(random);
        };
    }

    /**
     * Фабричный метод.
     *
     * @param type тип генератора лабиринта
     * @param isRandomPassageType будут ли генерироваться поверхности монеты или болота в лабиринте
     * @return генератор лабиринта
     */
    public static Generator createGenerator(GeneratorType type, boolean isRandomPassageType) {
        Random random = new Random();

        return switch (type) {
            case DFS -> new DFSGenerator(random, isRandomPassageType);
            case HUNTKILL -> new HuntKillGenerator(random, isRandomPassageType);
            case PRIM -> new PrimGenerator(random, isRandomPassageType);
        };
    }
}
