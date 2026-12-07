package year2026.puzzle7.locations;

import lombok.Getter;
import org.javatuples.Pair;

import java.util.List;

public abstract class LocationB {
    @Getter
    String id;
    Integer row;
    Integer column;
    @Getter
    boolean resolved = false;

    public abstract Pair<Integer, Integer> getLocation(List<LocationB> locations);
}
