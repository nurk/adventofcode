package year2026.puzzle7;

import org.javatuples.Pair;
import util.Utils;
import year2026.puzzle7.locations.BetweenLocation;
import year2026.puzzle7.locations.ExactLocation;
import year2026.puzzle7.locations.FromLocation;
import year2026.puzzle7.locations.LocationB;

import java.util.List;

/**
 * Part A: 19621,15815
 */
public class Puzzle7 {

    static void main(String[] args) {
        List<Location> locations = Utils.getInput("2026/input7.txt", Location::new);

        List<LocationB> locationBS = Utils.getInput("2026/input7.txt").stream()
                .map(s -> {
                    if (s.contains(" is between ")) {
                        return new BetweenLocation(s);
                    } else if (s.contains(" is at ")) {
                        return new ExactLocation(s);
                    } else if (s.contains(" is ")) {
                        return new FromLocation(s);
                    } else {
                        throw new RuntimeException("Unknown location type: " + s);
                    }
                }).toList();


        partA(locations, locationBS);
        partB(locationBS);

    }

    private static void partB(List<LocationB> locationBS) {
        Pair<Integer, Integer> x = findLocationB(locationBS, "X").getFirst().getLocation(locationBS);
        System.out.println("Part B: " + x.getValue0() + "," + x.getValue1());
    }

    private static void partA(List<Location> locations, List<LocationB> locationBS) {
        Pair<Integer, Integer> shovel = findLocation(locations, "SHOVEL").getFirst().getLocation(locations);
        Pair<Integer, Integer> shovelB = findLocationB(locationBS, "SHOVEL").getFirst().getLocation(locationBS);
        System.out.println("Part A: " + shovel.getValue0() + "," + shovel.getValue1());
        System.out.println("Part A (B): " + shovelB.getValue0() + "," + shovelB.getValue1());
    }

    public static List<Location> findLocation(List<Location> locations, String id) {
        return locations.stream()
                .filter(location -> location.getId().equals(id))
                .toList();
    }

    public static List<LocationB> findLocationB(List<LocationB> locations, String id) {
        return locations.stream()
                .filter(location -> location.getId().equals(id))
                .toList();
    }
}
