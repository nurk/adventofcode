package year2020.puzzle19new;

import util.Utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Part A: 129
 */
public class Puzzle19 {
    static void main() {
        List<String> input = Utils.getInput("2020/input19.txt");

        List<List<String>> lists = Utils.splitOnBlankLine(input);

        List<String> rulesStrings = lists.get(0);
        List<String> messages = lists.get(1);

        Map<Integer, Rule> rules = new HashMap<>();
        for (String ruleString : rulesStrings) {
            Rule rule = new Rule(ruleString);
            rules.put(rule.getRuleNumber(), rule);
        }

        Rule ruleZero = rules.get(0);
        long matches = messages.stream()
                .filter(message -> ruleZero.matches(message, rules))
                .count();

        System.out.println("Part A: " + matches);

        //8: 42 | 42 8
        //11: 42 31 | 42 11 31
        rules.put(8, new Rule("8: 42 | 42 8"));
        rules.put(11, new Rule("11: 42 31 | 42 11 31"));

        System.out.println("Part B: " + messages.stream()
                .filter(message -> ruleZero.matches(message, rules))
                .count());
    }
}
