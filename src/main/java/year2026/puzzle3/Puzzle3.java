package year2026.puzzle3;

import util.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * Part A: 325
 * Part B: 1252
 */
public class Puzzle3 {
    static void main() {
        List<String> input = new ArrayList<>(Utils.getInput("2026/input3.txt"));

        Forest forest = new Forest(input);
        System.out.println("Part A: " + forest.countSquares());

        ForestB forestB = new ForestB(input);
        System.out.println("Part B: " + forestB.countSquares());
    }
}
