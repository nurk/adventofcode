package year2026.puzzle5;

import org.apache.commons.collections4.IteratorUtils;
import org.apache.commons.collections4.iterators.PermutationIterator;
import util.Utils;

import java.util.*;

/**
 * Part A: 14771
 * Part B: 43203833
 */
public class Puzzle5 {
    static void main() {
        List<String> inputs = new ArrayList<>(Utils.getInput("2026/input5.txt"));

        List<Button> buttons = Arrays.stream(inputs.getFirst().split(" "))
                .map(Button::new)
                .toList();

        partA(buttons);
        partABetter(buttons);
        partB(buttons);
    }

    private static void partB(List<Button> buttons) {
        Set<Long> outputs = new HashSet<>();
        outputs.add(0L);
        while (true) {
            int size = outputs.size();
            for (Long output : new HashSet<>(outputs)) {
                for (Button button : buttons) {
                    outputs.add(button.limitedHit(output));
                }
            }

            if (size == outputs.size()) {
                break;
            }
        }
        System.out.println("Part B: " + outputs.stream().mapToLong(Long::longValue).sum());
    }

    private static void partABetter(List<Button> buttons) {
        // after figuring out B, this is way better
        Set<Long> outputs = new HashSet<>();
        outputs.add(0L);
        int loops = 0;
        while (loops < 3) {
            loops++;
            for (Long output : new HashSet<>(outputs)) {
                for (Button button : buttons) {
                    outputs.add(button.hit(output));
                }
            }
        }
        System.out.println("Part A Better: " + outputs.stream().mapToLong(Long::longValue).sum());
    }

    private static void partA(List<Button> buttons) {
        List<List<Button>> buttonCombos = createPermutations(buttons);
        Set<Long> outputs = new HashSet<>();
        // no button press
        outputs.add(0L);

        buttonCombos.forEach(combo -> {
            long value = 0;
            for (Button button : combo) {
                value = button.hit(value);
            }
            outputs.add(value);
        });

        System.out.println("Part A: " + outputs.stream().mapToLong(Long::longValue).sum());
    }

    static List<List<Button>> createPermutations(List<Button> buttons) {
        List<List<Button>> permutations = new ArrayList<>();

        // all single button presses
        buttons.forEach(button -> permutations.add(List.of(button)));

        // all combinations of 2 buttons
        for (int i = 0; i < buttons.size(); i++) {
            for (Button button : buttons) {
                List<Button> perm = List.of(buttons.get(i), button);
                IteratorUtils.stream(new PermutationIterator<>(perm))
                        .forEach(permutations::add);
            }
        }

        // all combinations of 3 buttons
        for (int i = 0; i < buttons.size(); i++) {
            for (int j = 0; j < buttons.size(); j++) {
                for (Button button : buttons) {
                    List<Button> perm = List.of(buttons.get(i), buttons.get(j), button);
                    IteratorUtils.stream(new PermutationIterator<>(perm))
                            .forEach(permutations::add);
                }
            }
        }

        return permutations;
    }
}
