package year2026.puzzle11;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;

import java.util.HashSet;
import java.util.Set;

public class Condition implements Evaluable {

    //... if acc < Y means the instruction is only run if the accumulator's value is less than Y.
    //... if acc > Y means the instruction is only run if the accumulator's value is greater than Y.

    private final String orginalInput;
    private final Formula formula;
    private final String comparator;
    private final long operand;

    public Condition(String input) {
        this.orginalInput = input;
        this.formula = new Formula(StringUtils.substringBefore(orginalInput, " if "));
        String[] parts = StringUtils.substringAfter(orginalInput, " if ").split(" ");
        this.comparator = parts[1];
        this.operand = Long.parseLong(parts[2]);
    }

    @Override
    public long evaluate(long input) {
        if (Strings.CS.equals(comparator, "<")) {
            if (input < operand) {
                return formula.evaluate(input);
            } else {
                return input;
            }
        } else if (Strings.CS.equals(comparator, ">")) {
            if (input > operand) {
                return formula.evaluate(input);
            } else {
                return input;
            }
        } else {
            throw new IllegalArgumentException("Unknown comparator: " + comparator);
        }
    }

    @Override
    public Set<Range> inverseEvaluate(Range range) {
        Set<Range> result = new HashSet<>();
        if (Strings.CS.equals(comparator, "<")) {
            // add intersection if false, keep unchanged outputs
            addIntersection(result, range, operand, Long.MAX_VALUE);
            // add intersection if true (inverseEvaluate on formula always returns a single range.)
            for (Range inputRange : formula.inverseEvaluate(range)) {
                addIntersection(result, inputRange, Long.MIN_VALUE, operand - 1);
            }

        } else if (Strings.CS.equals(comparator, ">")) {
            //add intersection if false, keep unchanged outputs
            addIntersection(result, range, Long.MIN_VALUE, operand);
            // add intersection if true (inverseEvaluate on formula always returns a single range.)
            for (Range inputRange : formula.inverseEvaluate(range)) {
                addIntersection(result, inputRange, operand + 1, Long.MAX_VALUE);
            }

        } else {
            throw new IllegalArgumentException("Unknown comparator: " + comparator);
        }
        return result;
    }

    private void addIntersection(Set<Range> result, Range range, long min, long max) {
        // if range overlaps with [min, max], add the intersection with [min, max] to the result
        long intersectionMin = Math.max(range.min(), min);
        long intersectionMax = Math.min(range.max(), max);
        if (intersectionMin <= intersectionMax) {
            result.add(new Range(intersectionMin, intersectionMax));
        }
    }
}
