package year2026.puzzle1;

import util.Utils;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Part A: 558775350
 * Part B: 85599756
 */
public class Puzzle1 {
    static void main() {
        List<Integer> input = Utils.getInput("2026/input1.txt", Integer::parseInt);

        Map<Integer, Integer> frequency = input
                .stream()
                .collect(Collectors.toMap(i -> i, _ -> 1, Integer::sum));
        List<Integer> sortedDesc = frequency
                .entrySet()
                .stream()
                .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
                .map(Map.Entry::getKey)
                .toList();
        List<Integer> sortedAsc = frequency
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("Part A: " + sortedDesc.get(0) * sortedDesc.get(1) * sortedDesc.get(2));
        System.out.println("Part B: " + sortedAsc.get(0) * sortedAsc.get(1) * sortedAsc.get(2));

    }
}
