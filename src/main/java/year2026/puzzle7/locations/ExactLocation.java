package year2026.puzzle7.locations;

import org.javatuples.Pair;

import java.util.List;

public class ExactLocation extends LocationB {

    public ExactLocation(String input) {
        //A is at 10606,13707
        String[] parts = input.split(" is at ");
        this.id = parts[0];
        String[] coords = parts[1].split(",");
        this.row = Integer.parseInt(coords[0]);
        this.column = Integer.parseInt(coords[1]);
        this.resolved = true;
    }

    @Override
    public Pair<Integer, Integer> getLocation(List<LocationB> locations) {
        return Pair.with(this.row, this.column);
    }
}
