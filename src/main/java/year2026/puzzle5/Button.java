package year2026.puzzle5;

public class Button {

    private final String parsedInput;

    public Button(String input) {
        parsedInput = input.replace("[", "").replace("]", "");
    }

    public long hit(long input) {
        if (parsedInput.equals("bksp")) {
            return input / 10;
        } else if (parsedInput.equals("oct")) {
            return Long.parseLong(Long.toOctalString(input));
        } else if (parsedInput.contains("->")) {
            String[] split = parsedInput.split("->");
            String toBeReplaced = split[0];
            String replacement = split[1];
            return Long.parseLong(String.valueOf(input).replace(toBeReplaced, replacement));
        } else if (parsedInput.startsWith("/")) {
            long divider = Long.parseLong(parsedInput.substring(1));
            return input / divider;
        } else if (parsedInput.startsWith("*")) {
            long multiplier = Long.parseLong(parsedInput.substring(1));
            return input * multiplier;
        } else {
            return Long.parseLong(input + parsedInput);
        }
    }

    public long limitedHit(long input) {
        long result = hit(input);
        if (result > 9999L) {
            return input;
        } else {
            return result;
        }
    }
}
