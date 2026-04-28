package ru.dstu.labyrinths.solver;

import ru.dstu.labyrinths.model.Maze;
import ru.dstu.labyrinths.model.Point;
import java.util.*;
import ru.dstu.labyrinths.model.Cell;

public abstract class Pathfinder {
    protected static final int[] DR = {-1, 1, 0, 0};
    protected static final int[] DC = {0, 0, -1, 1};

    public List<Point> findPath(Maze maze) {
        Point start = maze.getStart();
        Point finish = maze.getFinish();

        int[][] dist = new int[maze.getHeight()][maze.getWidth()];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[start.row()][start.col()] = 0;

        Point[][] prev = new Point[maze.getHeight()][maze.getWidth()];

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[2]));
        pq.offer(new int[]{start.row(), start.col(), 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int r = current[0], c = current[1];
            System.out.println("r = " + r);
            System.out.println("c = " + c);
            int currentDist = current[2];
            if (currentDist > dist[r][c]) continue;
            if (r == finish.row() && c == finish.col()) break;

            for (int i = 0; i < 4; i++) {
                    int nr = r + DR[i], nc = c + DC[i];

                    if (maze.isValid(nr, nc)) {

                        int newDist = dist[r][c] + 1;
                        if (newDist < dist[nr][nc]) {
                            dist[nr][nc] = newDist;
                            prev[nr][nc] = new Point(r, c);
                            int priority = calculatePriority(nr, nc, newDist, finish);
                            System.out.println("i = " + i);
                            System.out.println("nr = " + nr);
                            System.out.println("nc = " + nc);
                            pq.offer(new int[]{nr, nc, newDist});
                        }
                    }
            }
        }
        for (int r = 0; r < maze.getHeight(); r++) {
            for (int c = 0; c < maze.getWidth(); c++) {
                if (prev[r][c] != null) System.out.print(".");
                else if (maze.getCell(r, c) == Cell.WALL) System.out.print("#");
                else System.out.print(" ");
            }
            System.out.println();
        }
        return reconstructPath(prev, finish);
    }

    protected abstract int calculatePriority(int r, int c, int distFromStart, Point finish);

    private List<Point> reconstructPath(Point[][] prev, Point finish) {
        if (prev[finish.row()][finish.col()] == null) {
            return Collections.emptyList();
        }

        List<Point> path = new ArrayList<>();
        Point curr = finish;
        while (curr != null) {
            path.add(curr);
            curr = prev[curr.row()][curr.col()];
        }
        Collections.reverse(path);
        return path;
    }
}