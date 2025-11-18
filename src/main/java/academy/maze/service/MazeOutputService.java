package academy.maze.service;

import academy.maze.util.MazeIO;
import java.io.IOException;

public class MazeOutputService {

    public void output(String mazeString, String outputFile) {
        if (outputFile == null) {
            MazeIO.printMaze(mazeString);
        } else {
            try {
                MazeIO.saveToFile(mazeString, outputFile);
                System.out.println("File saved: " + outputFile);
            } catch (IOException e) {
                throw new RuntimeException("Error saving to file: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Bad filename: " + e.getMessage());
            }
        }
    }
}
