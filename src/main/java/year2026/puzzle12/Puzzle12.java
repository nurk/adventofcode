package year2026.puzzle12;

import util.Utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Puzzle12 {
    static void main() {
        List<String> input = Utils.getInput("2026/input12test.txt");
        List<List<String>> lists = Utils.splitOnBlankLine(input).stream()
                .filter(l -> !l.isEmpty())
                .toList();

        Map<String, Room> rooms = new HashMap<>();
        for (int i = 0; i < lists.size(); i = i + 3) {
            Room room = new Room(lists.subList(i, i + 3));
            rooms.put(room.getLetter(), room);
            for (ShortestPath path : room.getMundaneRoom().getShortestPaths()) {
                System.out.printf("%s: %s -> %s = %d%n", room.getLetter(), path.entry(), path.exit(), path.cost());
            }
            if (room.getMundaneRoom().getShortestPaths().isEmpty()) {
                System.out.printf("%s: No paths found%n", room.getLetter());
            }
        }


        rooms.values().forEach(r -> r.buildRecursiveRoomShortestPaths(rooms));
        System.out.println(rooms.get("T").getRecursiveCost("L", "R"));
        System.out.println();
    }
}
