package year2026.puzzle4;

import util.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * Part A: 8221
 * Part B: 1837
 */
public class Puzzle4 {
    static void main() {
        List<String> inputs = new ArrayList<>(Utils.getInput("2026/input4.txt"));

        System.out.println("Part A: " + inputs.stream()
                .map(SequenceFinder::new)
                .map(SequenceFinder::shortestSequenceLength)
                .mapToLong(Integer::longValue)
                .sum());

        System.out.println("Part B: " + new SequenceFinder(String.join("", inputs)).shortestSequenceLength());

        System.out.println();
    }


}
