package ru.dstu.labyrinths.solver;

import ru.dstu.labyrinths.model.Point;

public class AStarPathfinder extends Pathfinder {
    @Override
    protected int calculatePriority(int r, int c, int distFromStart, Point finish) {
        int heuristic = Math.abs(r - finish.row()) + Math.abs(c - finish.col());
        return distFromStart + heuristic;
    }
}
