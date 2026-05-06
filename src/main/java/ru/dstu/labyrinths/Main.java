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
            // 1. Режим без аргументов
            if (args.length == 0) {
                System.out.println("Available solvers:");
                System.out.println("- dijkstra");
                System.out.println("- astar");
                return;
            }

            if (args.length != 5) {
                System.err.println("Error: Wrong number of arguments.");
                System.err.println("Usage: <algorithm> <input_file> <output_file> <height> <width>");
                return;
            }

            String algoName = args[0];
            String inputFile = args[1];
            String outputFile = args[2];

            int height;
            int width;

            try {
                height = Integer.parseInt(args[3]);
                width = Integer.parseInt(args[4]);
            } catch (NumberFormatException e) {
                System.err.println("Error: Height and width must be integers.");
                createEmptyFile(outputFile);
                return;
            }

            Pathfinder solver = SOLVERS.get(algoName.toLowerCase());
            if (solver == null) {
                System.err.println("Error: Unknown algorithm " + algoName);
                createEmptyFile(outputFile);
                return;
            }

            try {
                Maze maze = MazeReader.read(inputFile, height, width);
                List<Point> path = solver.findPath(maze);

                MazeWriter.write(outputFile, maze, path);

            } catch (IOException | MazeFormatException e) {
                System.err.println("Error: " + e.getMessage());
                createEmptyFile(outputFile);
            }
        }

        private static void createEmptyFile(String path) {
            try (FileWriter fw = new FileWriter(path)) {
            } catch (IOException ignored) {
            }
        }
    }