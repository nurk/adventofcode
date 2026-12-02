package year2026.puzzle2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Part A: 3529
 * Part B: 5815
 */
public class Puzzle2 {
    static void main() {
        String input = "yygoyovgyovyorrrorvovyvrogvrroorrvvvoorgrorrrgyrryovyyovrygrooyvoroovyroyoovyvoovvrroyvrvyggrroyvyorvoyrvgrrvvrorroryrvorvovyyrgyorryovyvvryggyovvyvovvrvovovrgvrvgovoyrrrrrvovrgvyyogogorvvgrrvoyoyrvryyvyrroyvgvrvvvvrororrrryyrvvovyooooroygvrvrorvrvrvoogrryggovogvygrvvrgvoorvgyyyrgryvvovrgvoorrvgrgyvyvvovoroororvgorrgvgyorgovvovrovorvroovrgvyovorogvovrrovorvyoooorogoygvvvvvgvyrogovgyovgrrrgyvrrgovrrorogrrorvyrvoyovorvygroyrorrgyyyrogryvyvvrovgvorvggvoovgroooyrrvyggygoryroyvorrvyovorrovyvovogyvrrvyoorgovoyggygvgrrgrvrrorvrggyvovoyvyyryoyoovyryrvyorgrrrvvrvrvvoyyvrvvgoyvvoovrvvvvgvyvyovgvrooyoogvgoogvyoorvrvrgvrvorogovvvrogvvoyggvygroooyrrrgyrrooryoovrvoyggrygyoorgyyrvrrrvvogoroyovorgryrroorrooogvrogyyryrorrgrrvogoyooroogyroorvryrggoovorrvygvvrgogooryrvvrvrgggyovrggyooovrgoggrvoyooggrvoorvygyrryvrgoryooorvgrgogovgrvyyooogrorgoyoyyyryryvvyyvrrrogvygrrrvvrgvoorgrrrygvvroroovovryrgoryrgrrvoyvgvgvorovorvvyvgrryrrryoyvyoorrorogyovyovrrrgryvrrrroorvogvvvyvggovyyvro";

        partA("r" + input);
        partB(input);
    }

    private static void partB(String input) {
        List<String> letters = new ArrayList<>(Arrays.asList(input.split("")));

        String currentLetter = "r";
        int totalDistance = 0;
        while (!letters.isEmpty()) {

            int maxDistance = 0;
            String maxLetter = "";
            for (String letter : letters) {
                int distance = distanceBetween("roygbv", currentLetter, letter);
                if (distance > maxDistance) {
                    maxDistance = distance;
                    maxLetter = letter;
                }
            }
            letters.remove(maxLetter);
            currentLetter = maxLetter;
            totalDistance += maxDistance;
        }

        System.out.println("Part B: " + totalDistance);
    }

    private static void partA(String input) {
        int distance = 0;
        for (int i = 0; i < input.length() - 1; i++) {
            char currentChar = input.charAt(i);
            char nextChar = input.charAt(i + 1);
            distance += distanceBetween("roygbv", String.valueOf(currentChar), String.valueOf(nextChar));
        }
        System.out.println("Part A: " + distance);
    }

    static int distanceBetween(String source, String start, String end) {
        if (start.equals(end)) {
            return source.length();
        }
        return Math.floorMod(source.indexOf(end) - source.indexOf(start), source.length());
    }
}
