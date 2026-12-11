package year2026.puzzle11;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;

import java.util.Set;

public class Formula implements Evaluable {

    //acc = acc + X takes the current value of the accumulator, adds X to it, and stores the result back into the accumulator.
    //acc = X - acc takes the value X, subtracts the value of the accumulator from it, and stores the result into the accumulator.

    private final String orginalInput;
    private final String operator;
    private final long operand;

    public Formula(String input) {
        this.orginalInput = input;
        String[] parts = StringUtils.substringAfter(orginalInput, "acc = ").split(" ");
        this.operator = parts[1];
        if (Strings.CS.equals(parts[0], "acc")) {
            this.operand = Long.parseLong(parts[2]);
        } else {
            this.operand = Long.parseLong(parts[0]);
        }
    }

    @Override
    public long evaluate(long input) {
        if (Strings.CS.equals(operator, "+")) {
            return input + operand;
        } else if (Strings.CS.equals(operator, "-")) {
            return operand - input;
        } else {
            throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    @Override
    public Set<Range> inverseEvaluate(Range range) {
        if (Strings.CS.equals(operator, "+")) {
            return Set.of(new Range(range.min() - operand, range.max() - operand));
        } else if (Strings.CS.equals(operator, "-")) {
            return Set.of(new Range(operand - range.max(), operand - range.min()));
        } else {
            throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }


}
