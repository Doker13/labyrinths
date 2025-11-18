package academy.maze.service;

import academy.maze.generator.Generator;
import academy.maze.generator.GeneratorFactory;
import academy.maze.generator.GeneratorType;
import academy.maze.model.Maze;
import java.util.Random;

public class MazeGenerateService {

    public Maze generate(GeneratorType algorithm,
                         int width,
                         int height,
                         boolean allowRandomPassage,
                         Integer cutWalls) {
        Generator generator;
        try {
            generator = GeneratorFactory.createGenerator(algorithm, allowRandomPassage);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid algorithm: " + algorithm + " (Available: DFS, Prim, HuntKill)");
        }

        Maze maze;
        try {
            maze = generator.generate(width, height);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Unable to generate maze: " + e.getMessage());
        }

        if (cutWalls != null) {
            try {
                maze = maze.cutRandomWalls(new Random(), cutWalls);
            } catch (IllegalStateException e) {
                throw new RuntimeException("Unable to cut walls: " + e.getMessage());
            }
        }

        return maze;
    }
}
