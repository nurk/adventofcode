package year2026.puzzle12;

import lombok.Getter;
import org.javatuples.Pair;
import org.javatuples.Triplet;

import java.util.*;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.*;

public class RecursiveRoom {

    @Getter
    private final String[][] board;

    public RecursiveRoom(List<String> input) {
        board = new String[input.size()][input.getFirst().length()];
        IntStream.range(0, input.size())
                .forEach(row -> {
                    List<String> columns = Arrays.stream(input.get(row).split("")).toList();
                    IntStream.range(0, columns.size())
                            .forEach(column -> board[row][column] = columns.get(column));
                });
    }

    @Override
    public String toString() {
        return Arrays.stream(board)
                .map(points -> String.join("", points))
                .collect(joining("\n"));
    }

    public Long shortestPathLength(Point start, Point end, String entryDirection, String exitDirection, Map<String, Room> rooms) {
        Room endRoom = rooms.get(board[end.row()][end.column()]);
        Deque<Pair<Point, String>> queue = new ArrayDeque<>();
        Map<Pair<Point, String>, Pair<List<Point>, Long>> costSoFar = new HashMap<>();

        Room startRoom = rooms.get(board[start.row()][start.column()]);
        startRoom.getMundaneRoom().getShortestPaths()
                .stream()
                .filter(p -> p.entry().equals(entryDirection))
                .forEach(p -> {
                    queue.add(Pair.with(start, entryDirection + p.exit()));
                    costSoFar.put(Pair.with(start, entryDirection + p.exit()), Pair.with(List.of(start), p.cost()));
                });

        while (!queue.isEmpty()) {
            Pair<Point, String> current = queue.pop();

            if (current.getValue0().equals(end) && endRoom.getMundaneCost(current.getValue1().substring(1), exitDirection).isPresent()) {
                System.out.println("Found path from " + costSoFar.get(current).getValue0().getFirst() + " to " + costSoFar.get(current).getValue0().getLast() + " with cost: " + (costSoFar.get(current).getValue1() + endRoom.getMundaneCost(current.getValue1().substring(1), exitDirection).get()));
                return costSoFar.get(current).getValue1() + endRoom.getMundaneCost(current.getValue1().substring(1), exitDirection).get();
            }

            long currentCost = costSoFar.get(current).getValue1();

            for (Triplet<Point, Long, String> next : getNexts(current, rooms)) {
                long newCost = currentCost + next.getValue1();
                Pair<Point, String> nextPair = Pair.with(next.getValue0(), next.getValue2());
                if (!costSoFar.containsKey(nextPair) || newCost < costSoFar.get(nextPair).getValue1()) {
                    List<Point> newPath = new ArrayList<>(costSoFar.get(current).getValue0());
                    newPath.add(next.getValue0());
                    costSoFar.put(nextPair, Pair.with(newPath, newCost));
                    queue.addLast(nextPair);
                }
            }
        }

        return Long.MAX_VALUE;
    }

    private List<Triplet<Point, Long, String>> getNexts(Pair<Point, String> current,
                                                        Map<String, Room> rooms) {
        List<Triplet<Point, Long, String>> nexts = new ArrayList<>();

        String currentExit = current.getValue1().substring(1);

        Point nextPoint = switch (currentExit) {
            case "T" -> new Point(current.getValue0().row() - 1, current.getValue0().column());
            case "B" -> new Point(current.getValue0().row() + 1, current.getValue0().column());
            case "L" -> new Point(current.getValue0().row(), current.getValue0().column() - 1);
            case "R" -> new Point(current.getValue0().row(), current.getValue0().column() + 1);
            default -> throw new IllegalStateException("Unexpected value: " + currentExit);
        };
        if (isValidPoint(nextPoint)) {
            Room nextRoom = rooms.get(board[nextPoint.row()][nextPoint.column()]);
            String nextEntry = switch (currentExit) {
                case "T" -> "B";
                case "B" -> "T";
                case "L" -> "R";
                case "R" -> "L";
                default -> throw new IllegalStateException("Unexpected value: " + currentExit);
            };

            nextRoom.getMundaneRoom().getShortestPaths()
                    .stream()
                    .filter(p -> p.entry().equals(nextEntry))
                    .forEach(p -> {
                        nexts.add(Triplet.with(nextPoint, p.cost(), nextEntry + p.exit()));
                    });

        }
        return nexts;
    }

    private boolean isValidPoint(Point point) {
        try {
            String s = board[point.row()][point.column()];
            return true;
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
    }

    public List<Point> getEntries() {
        List<Point> entries = new ArrayList<>();
        for (int row = 0; row < board.length; row++) {
            entries.add(new Point(row, 0));
        }

        return entries;
    }

    public List<Point> getExits() {
        List<Point> exits = new ArrayList<>();
        for (int row = 0; row < board.length; row++) {
            exits.add(new Point(row, board[row].length - 1));
        }

        return exits;
    }
}
