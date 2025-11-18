package academy.maze.service;

import academy.maze.generator.Generator;
import academy.maze.generator.GeneratorFactory;
import academy.maze.generator.GeneratorType;
import academy.maze.model.Maze;
import academy.maze.util.MazeSizeValidator;
import java.util.Random;

public class MazeGenerateService {

    public Maze generate(GeneratorType algorithm, int width, int height, boolean allowRandomPassage, Integer cutWalls) {

        Generator generator = GeneratorFactory.createGenerator(algorithm, allowRandomPassage);

        Maze maze;
        try {
            MazeSizeValidator.validateSize(width, height);
            maze = generator.generate(width + 2, height + 2);
        } catch (Exception e) {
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
