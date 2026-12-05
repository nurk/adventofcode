package year2020.puzzle19new;

import lombok.Getter;

import java.util.*;

public class Rule {

    private final boolean isLiteral;
    private final String literal;
    private final List<List<Integer>> subRules = new ArrayList<>();
    @Getter
    private final Integer ruleNumber;

    public Rule(String rule) {
        String[] split = rule.split(": ");
        ruleNumber = Integer.parseInt(split[0]);

        if (split[1].contains("\"")) {
            isLiteral = true;
            literal = split[1].replace("\"", "");
        } else {
            isLiteral = false;
            literal = null;
            String[] subRules = split[1].split(" \\| ");
            for (String subrule : subRules) {
                List<Integer> subRuleList = new ArrayList<>();
                for (String num : subrule.split(" ")) {
                    subRuleList.add(Integer.parseInt(num));
                }
                this.subRules.add(List.copyOf(subRuleList));
            }
        }
    }

    public boolean matches(String message, Map<Integer, Rule> rules) {
        return match(message, 0, rules).contains(message.length());
    }

    // Returns every position where this rule can finish matching when started at the given position.
    private Set<Integer> match(String message, int position, Map<Integer, Rule> rules) {
        if (isLiteral) {
            return message.startsWith(literal, position) ? Set.of(position + literal.length()) : Set.of();
        }

        Set<Integer> endPositions = new HashSet<>();
        for (List<Integer> sequence : subRules) {
            Set<Integer> currentPositions = Set.of(position);
            for (int subRuleNumber : sequence) {
                Rule subRule = rules.get(subRuleNumber);
                Set<Integer> nextPositions = new HashSet<>();
                for (int currentPosition : currentPositions) {
                    nextPositions.addAll(subRule.match(message, currentPosition, rules));
                }
                currentPositions = nextPositions;
                if (currentPositions.isEmpty()) {
                    break;
                }
            }
            endPositions.addAll(currentPositions);
        }
        return endPositions;
    }
}
