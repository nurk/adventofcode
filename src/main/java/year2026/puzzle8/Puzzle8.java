package year2026.puzzle8;

import org.apache.commons.lang3.StringUtils;

/**
 * Part A: hfdwnrcnqcdwnqhf
 * Part B: rchfddcqnrchfnwd
 */
public class Puzzle8 {
    static void main() {
        String seed = "abcde";
        int start = 60;
        int length = 8;

        seed = "hrcqnwdf";
        start = 1454;
        length = 16;

        partA(seed, start, length);
        partB(seed, start, length);
    }

    private static void partA(String seed, int start, int length) {
        int minLength = start + length;

        String current = seed;
        int loop = 1;
        while (current.length() < minLength) {
            current = current + StringUtils.reverse(StringUtils.substring(current, loop - 1, loop + loop - 1));
            loop++;
        }

        System.out.println("Part A: " + StringUtils.substring(current, start - 1, start + length - 1));
    }

    private static void partB(String seed, long start, int passwordLength) {
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < passwordLength; i++) {
            password.append(getCharAt(seed, 100000000000000L + start + i));
        }
        System.out.println("Part B: " + password);
    }

    private static String getCharAt(String seed, long position) {
        while (position > seed.length()) {
            long steps = getNumberOfStepsToReachPosition(seed, position);
            long lengthBeforeFinalStepStep = lengthAfterStep(seed, steps - 1);
            long positionInFinalStepBlock = position - lengthBeforeFinalStepStep;

            // each step copies steps number of characters in reverse order.
            // so the character came from steps + steps - positionInFinalStepBlock
            // if it was not in reverse order it would be steps + positionInFinalStepBlock -1 (It is one indexed)
            position = 2 * steps - positionInFinalStepBlock;
        }
        return String.valueOf(seed.charAt((int) position - 1));
    }

    private static long getNumberOfStepsToReachPosition(String seed, long position) {
        long steps = 1;
        while (lengthAfterStep(seed, steps) < position) {
            steps++;
        }
        return steps;
    }

    private static long lengthAfterStep(String seed, long step) {
        // sum of all ints in a series starting from 1 is n(n+1)/2
        return seed.length() + step * (step + 1) / 2;
    }

}
