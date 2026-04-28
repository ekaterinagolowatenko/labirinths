package ru.dstu.labyrinths.io;

import ru.dstu.labyrinths.model.Cell;
import ru.dstu.labyrinths.model.Maze;
import ru.dstu.labyrinths.model.Point;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Set;

public class MazeWriter {
    public static void write(String filePath, Maze maze, List<Point> path) throws IOException {
        if (path == null || path.isEmpty()) {
            try (FileWriter fw = new FileWriter(filePath)) {
            }
            return;
        }

        Set<Point> pathSet = Set.copyOf(path);

        try (FileWriter writer = new FileWriter(filePath)) {
            for (int r = 0; r < maze.getHeight(); r++) {
                for (int c = 0; c < maze.getWidth(); c++) {
                    Point p = new Point(r, c);
                    Cell currentCell = maze.getCell(r, c);
                    if (currentCell == Cell.START || currentCell == Cell.FINISH) {
                        writer.write(currentCell.getSymbol());
                    }
                    else if (pathSet.contains(p)) {
                        writer.write(Cell.PATH.getSymbol());
                    }
                    else {
                        writer.write(currentCell.getSymbol());
                    }
                }
                writer.write(System.lineSeparator());
            }
        }
    }
}