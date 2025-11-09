package academy.maze.model;

/**
 * Перечисление {@code CellType} описывает типы поверхностей в лабиринте и их вес.
 */
public enum CellType {
    WALL(Integer.MAX_VALUE),
    ROAD(2),
    SWAMP(3),
    COIN(1);

    private final Integer weight;

    CellType(Integer weight) {
        this.weight = weight;
    }

    public Integer getWeight() {
        return weight;
    }
}
