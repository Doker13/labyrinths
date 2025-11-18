package academy.maze.service;

import academy.maze.model.Maze;
import academy.maze.util.MazeAdapter;
import academy.maze.util.MazeIO;
import java.io.IOException;

public class MazeLoaderService {

    public Maze loadFromFile(String inputFile) {
        try {
            String inputMazeString = MazeIO.readFromFile(inputFile);
            return MazeAdapter.toMaze(inputMazeString);
        } catch (IOException e) {
            throw new RuntimeException("Error reading maze file: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Error parsing maze: " + e.getMessage());
        }
    }
}
