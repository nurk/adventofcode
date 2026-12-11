package year2026.puzzle11;

public record Range(long min, long max) {

    public long getSize() {
        return max - min + 1;
    }
}
