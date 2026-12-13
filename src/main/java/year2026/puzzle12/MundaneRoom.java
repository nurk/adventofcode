package year2026.puzzle12;

import lombok.Getter;

import java.util.*;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.*;

public class MundaneRoom {

    private final String[][] board;
    @Getter
    private final List<ShortestPath> shortestPaths = new ArrayList<>();

    public MundaneRoom(List<String> input) {
        board = new String[input.size()][input.getFirst().length()];
        IntStream.range(0, input.size())
                .forEach(row -> {
                    List<String> columns = Arrays.stream(input.get(row).split("")).toList();
                    IntStream.range(0, columns.size())
                            .forEach(column -> board[row][column] = columns.get(column));
                });

        calculateShortestPaths();
    }

    public int getSize() {
        return board.length;
    }

    private void calculateShortestPaths() {
        int rows = board.length;
        int columns = board[0].length;

        Point top = new Point(0, columns / 2);
        Point bottom = new Point(rows - 1, columns / 2);
        Point left = new Point(rows / 2, 0);
        Point right = new Point(rows / 2, columns - 1);

        long leftToRight = shortestPath(left, right);
        long leftToTop = shortestPath(left, top);
        long leftToBottom = shortestPath(left, bottom);
        long bottomToTop = shortestPath(bottom, top);
        long bottomToRight = shortestPath(bottom, right);
        long topToRight = shortestPath(top, right);

        if (leftToRight != Long.MAX_VALUE) {
            shortestPaths.add(new ShortestPath("L", "R", leftToRight));
            shortestPaths.add(new ShortestPath("R", "L", leftToRight));
        }
        if (leftToTop != Long.MAX_VALUE) {
            shortestPaths.add(new ShortestPath("L", "T", leftToTop));
            shortestPaths.add(new ShortestPath("T", "L", leftToTop));
        }
        if (leftToBottom != Long.MAX_VALUE) {
            shortestPaths.add(new ShortestPath("L", "B", leftToBottom));
            shortestPaths.add(new ShortestPath("B", "L", leftToBottom));
        }
        if (bottomToTop != Long.MAX_VALUE) {
            shortestPaths.add(new ShortestPath("B", "T", bottomToTop));
            shortestPaths.add(new ShortestPath("T", "B", bottomToTop));
        }
        if (bottomToRight != Long.MAX_VALUE) {
            shortestPaths.add(new ShortestPath("B", "R", bottomToRight));
            shortestPaths.add(new ShortestPath("R", "B", bottomToRight));
        }
        if (topToRight != Long.MAX_VALUE) {
            shortestPaths.add(new ShortestPath("T", "R", topToRight));
            shortestPaths.add(new ShortestPath("R", "T", topToRight));
        }
    }

    private long shortestPath(Point start, Point end) {
        Deque<Point> queue = new ArrayDeque<>();
        queue.addLast(start);

        Map<Point, Long> costSoFar = new HashMap<>();
        costSoFar.put(start, 0L);

        while (!queue.isEmpty()) {
            Point current = queue.pop();

            if (current.equals(end)) {
                return costSoFar.get(current);
            }

            long currentCost = costSoFar.get(current);
            long newCost = currentCost + 1;

            for (Point next : getValidNeighbors(current)) {
                if (!costSoFar.containsKey(next) || newCost < costSoFar.get(next)) {
                    costSoFar.put(next, newCost);
                    queue.addLast(next);
                }
            }
        }

        return Long.MAX_VALUE;
    }

    private List<Point> getValidNeighbors(Point current) {
        List<Point> neighbors = new ArrayList<>();
        Point[] potentialNeighbors = {
                Point.of(current.row() - 1, current.column()),
                Point.of(current.row() + 1, current.column()),
                Point.of(current.row(), current.column() - 1),
                Point.of(current.row(), current.column() + 1)
        };
        for (Point neighbor : potentialNeighbors) {
            if (isValidPoint(neighbor)) {
                neighbors.add(neighbor);
            }
        }
        return neighbors;
    }

    private boolean isValidPoint(Point point) {
        try {
            return board[point.row()][point.column()].equals(".");
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
    }


    @Override
    public String toString() {
        return Arrays.stream(board)
                .map(points -> String.join("", points))
                .collect(joining("\n"));
    }
}
