package ru.dstu.labyrinths;

import ru.dstu.labyrinths.exception.MazeFormatException;
import ru.dstu.labyrinths.io.MazeReader;
import ru.dstu.labyrinths.io.MazeWriter;
import ru.dstu.labyrinths.model.Maze;
import ru.dstu.labyrinths.model.Point;
import ru.dstu.labyrinths.solver.AStarPathfinder;
import ru.dstu.labyrinths.solver.DijkstraPathfinder;
import ru.dstu.labyrinths.solver.Pathfinder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;


    public class Main {
        private static final Map<String, Pathfinder> SOLVERS = Map.of(
                "dijkstra", new DijkstraPathfinder(),
                "astar", new AStarPathfinder()
        );

        public static void main(String[] args) {
            if (args.length != 5) {
                System.err.println("Usage: <algorithm> <input_file> <output_file> <height> <width>");
                createEmptyFile(args.length > 2 ? args[2] : "output.txt");
                return;
            }

            String algoName = args[0];
            String inputFile = args[1];
            String outputFile = args[2];
            int height = Integer.parseInt(args[3]);
            int width = Integer.parseInt(args[4]);

            Pathfinder solver = SOLVERS.get(algoName.toLowerCase());

            try {
                Maze maze = MazeReader.read(inputFile, height, width);
                System.out.println();
                for (int r = 0; r < maze.getHeight(); r++) {
                    for (int c = 0; c < maze.getWidth(); c++) {
                        System.out.print(maze.getCell(r, c).getSymbol());
                    }
                    System.out.println();
                }
                System.out.println();
                System.out.println("Maze loaded. Start: " + maze.getStart() + ", Finish: " + maze.getFinish());

                List<Point> path = solver.findPath(maze);

                if (path.isEmpty()) {
                    System.out.println("нуть не найден.");
                } else {
                    System.out.println("путь найден, длина: " + (path.size() - 1));
                }

                MazeWriter.write(outputFile, maze, path);

            } catch (IOException | MazeFormatException e) {
                System.err.println("ошибка: " + e.getMessage());
                createEmptyFile(outputFile);
            }
        }

        private static void createEmptyFile(String path) {
            try (FileWriter fw = new FileWriter(path)) { } catch (IOException ignored) {}
        }
    }