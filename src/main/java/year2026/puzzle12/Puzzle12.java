package year2026.puzzle12;

import util.Utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Part A: 905961868637174
 */
public class Puzzle12 {
    static void main() {
        List<String> input = Utils.getInput("2026/input12.txt");
        List<List<String>> lists = Utils.splitOnBlankLine(input).stream()
                .filter(l -> !l.isEmpty())
                .toList();

        Map<String, Room> rooms = new HashMap<>();
        for (int i = 0; i < lists.size(); i = i + 3) {
            Room room = new Room(lists.subList(i, i + 3));
            rooms.put(room.getLetter(), room);
        }


        for (int expansion = 0; expansion <= 8; expansion++) {
            rooms.values().forEach(r -> r.buildRecursiveRoomShortestPaths(rooms));
            rooms.values().forEach(Room::expand);
        }

        System.out.println("Part A: " + rooms.get("T").getCurrentShortestPaths().stream()
                .filter(p -> p.entry().equals("L") && p.exit().equals("R"))
                .findFirst().map(ShortestPath::cost).orElseThrow());
        System.out.println();
    }
}
