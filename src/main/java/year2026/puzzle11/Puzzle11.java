package year2026.puzzle11;

import util.Utils;

import java.util.*;

/**
 * Part A: 3046569031
 * Part B: 180502422585730
 */
public class Puzzle11 {
    static void main() {
        List<Evaluable> evaluables = Utils.getInput("2026/input11.txt").stream()
                .map(input -> {
                    if (input.contains(" if ")) {
                        return new Condition(input);
                    } else {
                        return new Formula(input);
                    }
                })
                .toList();

        long accumulator = 2026L;
        for (Evaluable evaluable : evaluables) {
            accumulator = evaluable.evaluate(accumulator);
        }

        System.out.println("Part A: " + accumulator);

        Set<Range> possibleInputs = new HashSet<>();
        possibleInputs.add(new Range(2026L, 2026L));
        for (int i = evaluables.size() - 1; i >= 0; i--) {
            Evaluable evaluable = evaluables.get(i);
            Set<Range> newPossibleInputs = new HashSet<>();
            for (Range range : possibleInputs) {
                newPossibleInputs.addAll(evaluable.inverseEvaluate(range));
            }
            possibleInputs = mergeRanges(newPossibleInputs);
        }

        long sum = possibleInputs.stream()
                .mapToLong(Range::getSize)
                .sum();
        System.out.println("Part B: " + sum);
    }

    private static Set<Range> mergeRanges(Set<Range> possibleInputs) {
        List<Range> sorted = new ArrayList<>(possibleInputs);
        sorted.sort(Comparator.comparingLong(Range::min));
        if (sorted.isEmpty()) {
            return new HashSet<>();
        }

        List<Range> merged = new ArrayList<>();
        Range current = sorted.getFirst();
        for (int i = 1; i < sorted.size(); i++) {
            Range next = sorted.get(i);
            boolean overlapsOrAdjacent = next.min() <= current.max() || (next.min() == current.max() + 1);
            if (overlapsOrAdjacent) {
                current = new Range(current.min(), Math.max(current.max(), next.max()));
            } else {
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);
        return new HashSet<>(merged);
    }
}
