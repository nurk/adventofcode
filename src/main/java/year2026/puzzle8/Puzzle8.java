package year2026.puzzle8;

import org.apache.commons.lang3.StringUtils;

/**
 * Part A: hfdwnrcnqcdwnqhf
 */
public class Puzzle8 {
    static void main() {
        String seed = "abcde";
        int start = 60;
        int length = 8;

//        seed = "hrcqnwdf";
//        start = 1454;
//        length = 16;

        int minLength = start + length;

        String current = seed;
        int loop = 1;
        while (current.length() < minLength) {
            current = current + StringUtils.reverse(StringUtils.substring(current, loop - 1, loop + loop - 1));
            loop++;
        }

        System.out.printf("Part A: " + StringUtils.substring(current, start - 1, start + length - 1));

        // this just will not work.
        loop = 1;
        String currentB = seed;
        long cuttoff = 0;
        while (currentB.length() + cuttoff < minLength + 100000000000000L) {
            currentB = currentB + StringUtils.reverse(StringUtils.substring(currentB, (int) (loop - 1 - cuttoff),
                    (int) (loop + loop - 1 - cuttoff)));

            if (currentB.length() > minLength) {
                int extra = currentB.length() - minLength;
                cuttoff += extra;
                currentB = StringUtils.substring(currentB, extra);
            }
            loop++;
        }

        int startB = (int) (start + 100000000000000L - cuttoff);
        System.out.println("Part B: " + StringUtils.substring(currentB, startB - 1, startB + length - 1));
    }
}
