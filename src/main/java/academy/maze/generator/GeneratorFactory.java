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
     * @param isOnlyRoadPassage будут ли генерироваться поверхности монеты или болота в лабиринте
     * @return генератор лабиринта
     */
    public static Generator createGenerator(GeneratorType type, boolean isOnlyRoadPassage) {
        Random random = new Random();

        return switch (type) {
            case DFS -> new DFSGenerator(random, isOnlyRoadPassage);
            case HUNTKILL -> new HuntKillGenerator(random, isOnlyRoadPassage);
            case PRIM -> new PrimGenerator(random, isOnlyRoadPassage);
        };
    }
}
