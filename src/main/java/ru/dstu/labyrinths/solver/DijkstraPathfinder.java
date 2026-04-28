package ru.dstu.labyrinths.solver;

import ru.dstu.labyrinths.model.Point;

public class DijkstraPathfinder extends Pathfinder {
    @Override
    protected int calculatePriority(int r, int c, int distFromStart, Point finish) {
        return distFromStart;
    }
}