package academy.maze.service;

import academy.maze.model.Maze;
import academy.maze.model.Path;
import academy.maze.util.MazeAdapter;

public class MazeRendererService {

    public String render(Maze maze, Path path, boolean unicode) {
        try {
            if (unicode) {
                return path == null
                    ? MazeAdapter.mazeToUnicode(maze)
                    : MazeAdapter.mazeToUnicode(maze, path);
            } else {
                return path == null
                    ? MazeAdapter.mazeToAscii(maze)
                    : MazeAdapter.mazeToAscii(maze, path);
            }
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Unable to convert generated maze to string: " + e.getMessage());
        }
    }
}
