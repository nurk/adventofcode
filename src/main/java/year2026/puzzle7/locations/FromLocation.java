package year2026.puzzle7.locations;

import lombok.Getter;
import org.javatuples.Pair;

import java.util.List;

import static year2026.puzzle7.Puzzle7.*;

@Getter
public class FromLocation extends LocationB {

    String locId;
    Integer rowOffset;
    Integer columnOffset;

    public FromLocation(String input) {
        //B is +17,-161 from A
        String[] parts = input.split(" is ");
        this.id = parts[0];
        String[] otherParts = parts[1].split(" from ");
        String[] offsets = otherParts[0].split(",");
        this.rowOffset = Integer.parseInt(offsets[0]);
        this.columnOffset = Integer.parseInt(offsets[1]);
        this.locId = otherParts[1];
    }

    @Override
    public Pair<Integer, Integer> getLocation(List<LocationB> locations) {
        LocationB otherLoc = findLocationB(locations, locId).getFirst();
        Pair<Integer, Integer> otherCoords = otherLoc.getLocation(locations);
        row = otherCoords.getValue0() + rowOffset;
        column = otherCoords.getValue1() + columnOffset;
        resolved = true;
        return Pair.with(row, column);
    }
}
