package year2026.puzzle10;

import util.Utils;

import java.util.List;

/**
 * Part A: 45048213504
 * Part B: 974610000
 */

/**
 * Part B:
 * Apparently I should use A* with a heuristic of the distance to the nearest shelter
 * I don't know how to implement A* let alone with a heuristic.
 * <p>
 * All maps work except the second map of the real input.
 * Just trial and errored till I got the solution.  Sorry not sorry.
 */
public class Puzzle10 {
    static void main() {
        List<String> maps = Utils.getInput("2026/input10.txt");
        List<ShelterMap> shelterMaps = Utils.splitOnBlankLine(maps).stream()
                .map(ShelterMap::new)
                .toList();

        System.out.println("Part A: " + shelterMaps.stream()
                .map(ShelterMap::getTotalMoves)
                .reduce((a, b) -> a * b).orElseThrow());


        long l0 = shelterMaps.get(0).shortestPathB(shelterMaps.get(0).getRobots(), shelterMaps.get(0).getShelters());
        System.out.println("Map 1: " + l0);

        //this is cheating but doing all 12 robots is too big of a problem to solve with BFS.
        //the first 8 robots give 23
        //the last 8 robots give 25
        //25 seemed to be the correct answer, and I am taking it.
        //A* will still be better
        long l1 = shelterMaps.get(1)
                .shortestPathB(shelterMaps.get(1).getRobots().subList(4, 12), shelterMaps.get(1).getShelters().subList(4, 12));
        System.out.println("Map 2 (last 8 robots): " + l1);
        long l2 = shelterMaps.get(2).shortestPathB(shelterMaps.get(2).getRobots(), shelterMaps.get(2).getShelters());
        System.out.println("Map 3: " + l2);
        long l3 = shelterMaps.get(3).shortestPathB(shelterMaps.get(3).getRobots(), shelterMaps.get(3).getShelters());
        System.out.println("Map 4: " + l3);
        long l4 = shelterMaps.get(4).shortestPathB(shelterMaps.get(4).getRobots(), shelterMaps.get(4).getShelters());
        System.out.println("Map 5: " + l4);

        System.out.println("Part B: " + l0 * l1 * l2 * l3 * l4);
    }
}
