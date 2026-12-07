package year2026.puzzle7;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;
import org.javatuples.Pair;

import java.util.List;

import static year2026.puzzle7.Puzzle7.*;

public class Location {
    @Getter
    private final String id;
    private final String input;

    private Integer row, column;
    private boolean resolved = false;

    public Location(String input) {
        this.input = input;
        id = StringUtils.substringBefore(this.input, " is");

        if (Strings.CS.contains(this.input, " is at ")) {
            String[] parts = StringUtils.substringAfter(this.input, " is at ").split(",");
            row = Integer.parseInt(parts[0]);
            column = Integer.parseInt(parts[1]);
            resolved = true;
        }
    }

    public Pair<Integer, Integer> getLocation(List<Location> locations) {
        if (resolved) {
            return Pair.with(row, column);
        }

        if (input.contains(" is between ")) {
            String[] parts = StringUtils.substringAfter(input, " is between ").split(" and ");
            Location loc1 = findLocation(locations, parts[0]).get(0);
            Location loc2 = findLocation(locations, parts[1]).get(0);
            Pair<Integer, Integer> loc1Coords = loc1.getLocation(locations);
            Pair<Integer, Integer> loc2Coords = loc2.getLocation(locations);
            row = (loc1Coords.getValue0() + loc2Coords.getValue0()) / 2;
            column = (loc1Coords.getValue1() + loc2Coords.getValue1()) / 2;
            resolved = true;
            return Pair.with(row, column);
        } else if (input.contains(" from ")) {
            String[] parts = StringUtils.substringAfter(input, " is ").split(" from ");
            Location otherLoc = findLocation(locations, parts[1]).get(0);
            Pair<Integer, Integer> otherCoords = otherLoc.getLocation(locations);
            String[] offsets = parts[0].split(",");
            int rowOffset = Integer.parseInt(offsets[0].replace("+", "").replace("-", ""));
            int colOffset = Integer.parseInt(offsets[1].replace("+", "").replace("-", ""));
            if (offsets[0].startsWith("-")) {
                rowOffset = -rowOffset;
            }
            if (offsets[1].startsWith("-")) {
                colOffset = -colOffset;
            }
            row = otherCoords.getValue0() + rowOffset;
            column = otherCoords.getValue1() + colOffset;
            resolved = true;
            return Pair.with(row, column);
        }

        throw new RuntimeException("Could not resolve location for " + id);
    }
}
