package ru.dstu.labyrinths.io;

import ru.dstu.labyrinths.exception.MazeFormatException;
import ru.dstu.labyrinths.model.Cell;
import ru.dstu.labyrinths.model.Maze;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MazeReader {

    public static Maze read(String filePath, int height, int width) throws IOException, MazeFormatException {
        Maze maze = new Maze(height, width);

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) { // 3. Открыли try
            for (int r = 0; r < height; r++) {
                String line = reader.readLine();
                System.out.println(line);
                if (line == null) throw new MazeFormatException("...");

                if (line.length() < width) {
                    throw new MazeFormatException("строка слишком короткая");
                }
                line = line.substring(0, width);

                for (int c = 0; c < width; c++) {
                    maze.setCell(r, c, Cell.fromChar(line.charAt(c)));
                }

            }
        }

        return maze;
    }

}