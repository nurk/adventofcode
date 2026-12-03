package year2026.puzzle3;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.*;

public class ForestB {

    private final String[][] board;

    public ForestB(List<String> input) {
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
                    List<Pair<Integer, Integer>> possibleNextTrees = getPossibleNextTrees(row, column);

                    for (Pair<Integer, Integer> nextPossibleTree : possibleNextTrees) {
                        if (isSquare(Pair.with(row, column), nextPossibleTree)) {
                            totalSquares++;
                        }
                    }
                }
            }
        }

        return totalSquares;
    }

    private boolean isSquare(Pair<Integer, Integer> treeA, Pair<Integer, Integer> treeB) {
        Pair<Integer, Integer> treeC = Pair.with(treeA.getValue0() + (treeB.getValue1() - treeA.getValue1()),
                treeA.getValue1() - (treeB.getValue0() - treeA.getValue0()));

        Pair<Integer, Integer> treeD = Pair.with(treeB.getValue0() + (treeB.getValue1() - treeA.getValue1()),
                treeB.getValue1() - (treeB.getValue0() - treeA.getValue0()));

        try {
            return board[treeC.getValue0()][treeC.getValue1()].equals("#") && board[treeD.getValue0()][treeD.getValue1()].equals("#");
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
    }

    private List<Pair<Integer, Integer>> getPossibleNextTrees(int row, int column) {
        List<Pair<Integer, Integer>> nextTrees = new ArrayList<>();

        for (int nextRow = row; nextRow < board.length; nextRow++) {
            for (int nextColumn = column + 1; nextColumn < board[row].length; nextColumn++) {
                if (board[nextRow][nextColumn].equals("#")) {
                    nextTrees.add(Pair.with(nextRow, nextColumn));
                }
            }
        }

        return nextTrees;
    }

    @Override
    public String toString() {
        return Arrays.stream(board)
                .map(points -> String.join("", points))
                .collect(joining("\n"));
    }
}
