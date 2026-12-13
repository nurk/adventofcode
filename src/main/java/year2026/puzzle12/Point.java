package year2026.puzzle12;

public record Point(int row, int column) {

    public static Point of(int row, int column) {
        return new Point(row, column);
    }
}
