package year2026.puzzle10;

import lombok.Getter;
import org.javatuples.Pair;

import java.util.*;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.*;

public class ShelterMap {
    @Getter
    private final List<Pair<Integer, Integer>> robots = new ArrayList<>();
    @Getter
    private final List<Pair<Integer, Integer>> shelters = new ArrayList<>();

    private final String[][] board;

    public ShelterMap(List<String> input) {
        board = new String[input.size()][input.getFirst().length()];
        IntStream.range(0, input.size())
                .forEach(row -> {
                    List<String> columns = Arrays.stream(input.get(row).split("")).toList();
                    IntStream.range(0, columns.size())
                            .forEach(column -> {
                                board[row][column] = columns.get(column);
                                if (board[row][column].equals("@")) {
                                    robots.add(Pair.with(row, column));
                                }
                                if (board[row][column].equals("S")) {
                                    shelters.add(Pair.with(row, column));
                                }

                            });
                });
    }

    public long shortestPathB(List<Pair<Integer, Integer>> robots, List<Pair<Integer, Integer>> shelters) {
        Deque<List<Pair<Integer, Integer>>> queue = new ArrayDeque<>();
        queue.add(new ArrayList<>(robots));

        Map<Pair<String, String>, Long> costSoFar = new HashMap<>();
        costSoFar.put(getStateKey(robots), 0L);

        while (!queue.isEmpty()) {
            if (queue.size() % 1000000 == 0) {
                System.out.println("queue size: " + queue.size());
            }
            List<Pair<Integer, Integer>> current = queue.pop();
            long currentCost = costSoFar.get(getStateKey(current));
            long newCost = currentCost + 1;

            if (current.equals(shelters)) {
                return currentCost;
            }

            for (List<Pair<Integer, Integer>> next : getTargetsB(current)) {
                Pair<String, String> stateKey = getStateKey(next);
                if (!costSoFar.containsKey(stateKey) || newCost < costSoFar.get(stateKey)) {
                    costSoFar.put(stateKey, newCost);
                    queue.addLast(next);
                }
            }
        }

        return Long.MAX_VALUE;
    }

    private Pair<String, String> getStateKey(List<Pair<Integer, Integer>> positions) {
        String rows = positions.stream().map(Pair::getValue0).map(String::valueOf).collect(joining(","));
        String cols = positions.stream().map(Pair::getValue1).map(String::valueOf).collect(joining(","));
        return Pair.with(rows, cols);
    }

    private List<List<Pair<Integer, Integer>>> getTargetsB(List<Pair<Integer, Integer>> current) {
        List<List<Pair<Integer, Integer>>> targetsList = new ArrayList<>();
        boolean anyValidMove = false;

        List<Pair<Integer, Integer>> targetUpList = new ArrayList<>();
        for (Pair<Integer, Integer> pair : current) {
            Pair<Integer, Integer> newPos = Pair.with(pair.getValue0() - 1, pair.getValue1());
            if (isFreeSpace(newPos)) {
                targetUpList.add(newPos);
                anyValidMove = true;
            } else {
                targetUpList.add(pair);
            }
        }
        if (anyValidMove) {
            targetsList.add(targetUpList);
        }

        anyValidMove = false;

        List<Pair<Integer, Integer>> targetDownList = new ArrayList<>();
        for (Pair<Integer, Integer> pair : current) {
            Pair<Integer, Integer> newPos = Pair.with(pair.getValue0() + 1, pair.getValue1());
            if (isFreeSpace(newPos)) {
                targetDownList.add(newPos);
                anyValidMove = true;
            } else {
                targetDownList.add(pair);
            }
        }
        if (anyValidMove) {
            targetsList.add(targetDownList);
        }

        anyValidMove = false;

        List<Pair<Integer, Integer>> targetLeftList = new ArrayList<>();
        for (Pair<Integer, Integer> pair : current) {
            Pair<Integer, Integer> newPos = Pair.with(pair.getValue0(), pair.getValue1() - 1);
            if (isFreeSpace(newPos)) {
                targetLeftList.add(newPos);
                anyValidMove = true;
            } else {
                targetLeftList.add(pair);
            }
        }
        if (anyValidMove) {
            targetsList.add(targetLeftList);
        }

        anyValidMove = false;

        List<Pair<Integer, Integer>> targetRightList = new ArrayList<>();
        for (Pair<Integer, Integer> pair : current) {
            Pair<Integer, Integer> newPos = Pair.with(pair.getValue0(), pair.getValue1() + 1);
            if (isFreeSpace(newPos)) {
                targetRightList.add(newPos);
                anyValidMove = true;
            } else {
                targetRightList.add(pair);
            }
        }
        if (anyValidMove) {
            targetsList.add(targetRightList);
        }
        targetsList.add(targetRightList);

        return targetsList;
    }

    public long getTotalMoves() {
        long totalMoves = 0;
        //deduced by looking at the map that every robot goes to its indexed shelter
        for (int i = 0; i < robots.size(); i++) {
            totalMoves += shortestPath(robots.get(i), shelters.get(i));
        }
        return totalMoves;
    }

    private long shortestPath(Pair<Integer, Integer> start, Pair<Integer, Integer> end) {
        Deque<Pair<Integer, Integer>> queue = new ArrayDeque<>();
        queue.addLast(start);

        Map<Pair<Integer, Integer>, Pair<Long, List<Pair<Integer, Integer>>>> costSoFar = new HashMap<>();
        costSoFar.put(start, Pair.with(0L, List.of(start)));

        while (!queue.isEmpty()) {
            Pair<Integer, Integer> current = queue.pop();

            if (current.equals(end)) {
                return costSoFar.get(current).getValue0();
            }

            long currentCost = costSoFar.get(current).getValue0();
            long newCost = currentCost + 1;

            for (Pair<Integer, Integer> next : getTargets(current)) {
                if (!costSoFar.containsKey(next) || newCost < costSoFar.get(next).getValue0()) {
                    List<Pair<Integer, Integer>> newList = new ArrayList<>(costSoFar.get(current).getValue1());
                    newList.add(next);
                    costSoFar.put(next, Pair.with(newCost, newList));
                    queue.addLast(next);
                }
            }

        }

        return Integer.MAX_VALUE;
    }

    private List<Pair<Integer, Integer>> getTargets(Pair<Integer, Integer> current) {
        List<Pair<Integer, Integer>> targets = new ArrayList<>();
        if (isFreeSpace(Pair.with(current.getValue0() + 1, current.getValue1()))) {
            targets.add(Pair.with(current.getValue0() + 1, current.getValue1()));
        }
        if (isFreeSpace(Pair.with(current.getValue0() - 1, current.getValue1()))) {
            targets.add(Pair.with(current.getValue0() - 1, current.getValue1()));
        }
        if (isFreeSpace(Pair.with(current.getValue0(), current.getValue1() + 1))) {
            targets.add(Pair.with(current.getValue0(), current.getValue1() + 1));
        }
        if (isFreeSpace(Pair.with(current.getValue0(), current.getValue1() - 1))) {
            targets.add(Pair.with(current.getValue0(), current.getValue1() - 1));
        }
        return targets;
    }

    private boolean isFreeSpace(Pair<Integer, Integer> space) {
        try {
            if (!board[space.getValue0()][space.getValue1()].equals("#")) {
                return true;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
        return false;
    }

    @Override
    public String toString() {
        return Arrays.stream(board)
                .map(points -> String.join("", Arrays.stream(points).map(String::valueOf).toList()))
                .collect(joining("\n"));
    }
}
