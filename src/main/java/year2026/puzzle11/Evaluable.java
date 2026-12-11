package year2026.puzzle11;

import java.util.Set;

public interface Evaluable {
    long evaluate(long input);

    Set<Range> inverseEvaluate(Range range);
}
