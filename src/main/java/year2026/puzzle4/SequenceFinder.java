package year2026.puzzle4;

import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SequenceFinder {
    private final String input;

    public SequenceFinder(String input) {
        this.input = input;
    }

    public int shortestSequenceLength() {
        for (int i = 1; i < input.length(); i++) {
            Map<Integer, Character> usedWildCards = new HashMap<>();
            String currentPattern = StringUtils.substring(input, 0, i);
            List<String> letterBlocks = letterBlocks(input, i);

            boolean isValid = true;
            for (String block : letterBlocks) {
                if (!doesPatternMatch(currentPattern, block, usedWildCards)) {
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                return i;
            }
        }
        return input.length();
    }

    private boolean doesPatternMatch(String currentPattern, String block, Map<Integer, Character> usedWildCards) {
        for (int i = 0; i < block.length(); i++) {
            char patternChar = currentPattern.charAt(i);
            char blockChar = block.charAt(i);

            if (patternChar == '?') {
                if (usedWildCards.containsKey(i)) {
                    patternChar = usedWildCards.get(i);
                } else if (blockChar != '?') {
                    usedWildCards.put(i, blockChar);
                    patternChar = blockChar;
                }
            }

            if (blockChar == '?') {
                if (usedWildCards.containsKey(i)) {
                    blockChar = usedWildCards.get(i);
                } else if (patternChar != '?') {
                    usedWildCards.put(i, patternChar);
                    blockChar = patternChar;
                }
            }

            if (!(patternChar == '?' || blockChar == '?' || patternChar == blockChar)) {
                return false;
            }
        }
        return true;
    }

    private List<String> letterBlocks(String input, int blockSize) {
        List<String> blocks = new ArrayList<>();
        for (int i = 0; i < input.length(); i += blockSize) {
            String block = StringUtils.substring(input, i, i + blockSize);
            blocks.add(block);
        }
        return blocks;
    }
}
