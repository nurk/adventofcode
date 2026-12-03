package year2026.puzzle3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.*;

public class Forest {

    private final String[][] board;

    public Forest(List<String> input) {
        board = new String[input.size()][input.getFirst().length()];
        IntStream.range(0, input.size())
                .forEach(row -> {
                    List<String> columns = Arrays.stream(input.get(row).split("")).toList();
                    IntStream.range(0, columns.size())
                            .forEach(column -> board[row][column] = columns.get(column));
                });
    }

    public long countSquares() {
        long totalSquares = 0;

        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (board[row][column].equals("#")) {
                    List<Integer> nextColumnsWithTrees = getNextColumnsWithTrees(row, column);

                    for (int nextColumn : nextColumnsWithTrees) {
                        if (isSquare(row, column, nextColumn)) {
                            totalSquares++;
                        }
                    }
                }
            }
        }

        return totalSquares;
    }

    private boolean isSquare(int row, int columnA, int columnB) {
        int alternateRow = row + columnB - columnA;

        try {
            return board[alternateRow][columnA].equals("#") && board[alternateRow][columnB].equals("#");
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
    }

    private List<Integer> getNextColumnsWithTrees(int row, int column) {
        List<Integer> nextColumns = new ArrayList<>();
        for (int nextColumn = column + 1; nextColumn < board[row].length; nextColumn++) {
            if (board[row][nextColumn].equals("#")) {
                nextColumns.add(nextColumn);
            }
        }
        return nextColumns;
    }

    @Override
    public String toString() {
        return Arrays.stream(board)
                .map(points -> String.join("", points))
                .collect(joining("\n"));
    }
}
