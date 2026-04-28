package ru.dstu.labyrinths.model;

public enum Cell {
    WALL('#'),
    EMPTY(' '),
    START('S'),
    FINISH('F'),
    PATH('.');

    private final char symbol;

    Cell(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    public static Cell fromChar(char c) {
        return switch (c) {
            case '#' -> WALL;
            case ' ' -> EMPTY;
            case 'S' -> START;
            case 'F' -> FINISH;
            case '.' -> PATH;
            default -> throw new IllegalArgumentException("Неизвестный символ лабиринта: " + c);
        };
    }
}
