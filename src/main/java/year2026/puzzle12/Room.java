package year2026.puzzle12;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

@Getter
public class Room {
    private final String letter;
    private final MundaneRoom mundaneRoom;
    private final RecursiveRoom recursiveRoom;

    public Room(List<List<String>> input) {
        letter = StringUtils.substringBetween(input.getFirst().getFirst(), "\"", "\"");
        recursiveRoom = new RecursiveRoom(input.get(1));
        mundaneRoom = new MundaneRoom(input.get(2));
    }
}
