package academy.maze.util;

import academy.maze.model.Point;
import picocli.CommandLine;

public class PointConverter implements CommandLine.ITypeConverter<Point> {

    @Override
    public Point convert(String coordinateStr) {
        String regex = "^\\d+,\\d+$";

        if (!coordinateStr.matches(regex)) {
            throw new IllegalArgumentException("Invalid coordinate format. Expected: x,y");
        }

        String[] parts = coordinateStr.split(",");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid coordinate format. Expected exactly two numbers");
        }

        try {
            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            return new Point(x, y);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid coordinate values. Both x and y must be integers", e);
        }
    }
}
