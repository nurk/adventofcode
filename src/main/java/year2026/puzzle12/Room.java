package year2026.puzzle12;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
public class Room {
    private final String letter;
    private final MundaneRoom mundaneRoom;
    private final RecursiveRoom recursiveRoom;

    private final List<ShortestPath> recursiveRoomShortestPaths = new ArrayList<>();
    private List<ShortestPath> currentShortestPaths;

    public Room(List<List<String>> input) {
        letter = StringUtils.substringBetween(input.getFirst().getFirst(), "\"", "\"");
        recursiveRoom = new RecursiveRoom(input.get(1));
        mundaneRoom = new MundaneRoom(input.get(2));
        currentShortestPaths = mundaneRoom.getShortestPaths();
    }

    public void expand() {
        currentShortestPaths = List.copyOf(recursiveRoomShortestPaths);
    }

    public void buildRecursiveRoomShortestPaths(Map<String, Room> rooms) {
        recursiveRoomShortestPaths.clear();
        int rows = recursiveRoom.getBoard().length;
        int columns = recursiveRoom.getBoard()[0].length;

        Point top = new Point(0, columns / 2);
        Point bottom = new Point(rows - 1, columns / 2);
        Point left = new Point(rows / 2, 0);
        Point right = new Point(rows / 2, columns - 1);

        long leftToRight = recursiveRoom.shortestPathLength(left, right, "L", "R", rooms);
        long leftToTop = recursiveRoom.shortestPathLength(left, top, "L", "T", rooms);
        long leftToBottom = recursiveRoom.shortestPathLength(left, bottom, "L", "B", rooms);
        long bottomToTop = recursiveRoom.shortestPathLength(bottom, top, "B", "T", rooms);
        long bottomToRight = recursiveRoom.shortestPathLength(bottom, right, "B", "R", rooms);
        long topToRight = recursiveRoom.shortestPathLength(top, right, "T", "R", rooms);

        if (leftToRight != Long.MAX_VALUE) {
            recursiveRoomShortestPaths.add(new ShortestPath("L", "R", leftToRight));
            recursiveRoomShortestPaths.add(new ShortestPath("R", "L", leftToRight));
        }
        if (leftToTop != Long.MAX_VALUE) {
            recursiveRoomShortestPaths.add(new ShortestPath("L", "T", leftToTop));
            recursiveRoomShortestPaths.add(new ShortestPath("T", "L", leftToTop));
        }
        if (leftToBottom != Long.MAX_VALUE) {
            recursiveRoomShortestPaths.add(new ShortestPath("L", "B", leftToBottom));
            recursiveRoomShortestPaths.add(new ShortestPath("B", "L", leftToBottom));
        }
        if (bottomToTop != Long.MAX_VALUE) {
            recursiveRoomShortestPaths.add(new ShortestPath("B", "T", bottomToTop));
            recursiveRoomShortestPaths.add(new ShortestPath("T", "B", bottomToTop));
        }
        if (bottomToRight != Long.MAX_VALUE) {
            recursiveRoomShortestPaths.add(new ShortestPath("B", "R", bottomToRight));
            recursiveRoomShortestPaths.add(new ShortestPath("R", "B", bottomToRight));
        }
        if (topToRight != Long.MAX_VALUE) {
            recursiveRoomShortestPaths.add(new ShortestPath("T", "R", topToRight));
            recursiveRoomShortestPaths.add(new ShortestPath("R", "T", topToRight));
        }
    }
}
