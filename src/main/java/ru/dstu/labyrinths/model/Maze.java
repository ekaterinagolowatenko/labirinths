package ru.dstu.labyrinths.model;

public class Maze {
    private final int height;
    private final int width;
    private final Cell[][] grid;
    private Point start;
    private Point finish;
    public Maze(int height, int width) {
        if (height <= 0 || width <= 0) {
            throw new IllegalArgumentException("размерв должны быть больше 0");
        }
        this.height = height;
        this.width = width;
        this.grid = new Cell[height][width];
    }

    public void setCell(int row, int col, Cell cell) {
        validateBounds(row, col);
        grid[row][col] = cell;

        if (cell == Cell.START) {
            System.out.println(row);
            System.out.println(col);
            start = new Point(row, col);
        } else if (cell == Cell.FINISH) {
            finish = new Point(row, col);
        }
    }

    public Cell getCell(int row, int col) {
        validateBounds(row, col);
        return grid[row][col];
    }

    public boolean isValid(int row, int col) {
        return row >= 0 && row < height &&
                col >= 0 && col < width &&
                grid[row][col] != Cell.WALL;
    }

    public int getHeight() { return height; }
    public int getWidth() { return width; }
    public Point getStart() { return start; }
    public Point getFinish() { return finish; }

    private void validateBounds(int row, int col) {
        if (row < 0 || row >= height || col < 0 || col >= width) {
            throw new IndexOutOfBoundsException(
                    "Координаты [" + row + "," + col + "] выходят за границы лабиринта " + height + "x" + width
            );
        }
    }
}
