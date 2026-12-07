package year2026.puzzle7.locations;

import org.javatuples.Pair;

import java.util.List;

import static year2026.puzzle7.Puzzle7.*;

public class BetweenLocation extends LocationB {

    String loc1Id;
    String loc2Id;

    public BetweenLocation(String input) {
        //D is between E and B
        String[] parts = input.split(" is between ");
        this.id = parts[0];
        String[] otherParts = parts[1].split(" and ");
        this.loc1Id = otherParts[0];
        this.loc2Id = otherParts[1];
    }

    @Override
    public Pair<Integer, Integer> getLocation(List<LocationB> locations) {
        LocationB loc1 = findLocationB(locations, loc1Id).getFirst();
        LocationB loc2 = findLocationB(locations, loc2Id).getFirst();
        Pair<Integer, Integer> loc1Coords = loc1.getLocation(locations);
        Pair<Integer, Integer> loc2Coords = loc2.getLocation(locations);
        row = (loc1Coords.getValue0() + loc2Coords.getValue0()) / 2;
        column = (loc1Coords.getValue1() + loc2Coords.getValue1()) / 2;
        resolved = true;
        return Pair.with(row, column);
    }
}
