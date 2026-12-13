package year2021.puzzle12;

import org.apache.commons.lang3.StringUtils;
import util.Utils;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Puzzle12 {
    public static void main(String[] args) {
        Map<String, List<String>> caves = new HashMap<>();
        Utils.getInput("2021/input12.txt", (s) -> s).stream()
                .map(s -> s.split("-"))
                .forEach(split -> {
                    caves.computeIfAbsent(split[0], s -> new ArrayList<>()).add(split[1]);
                    caves.computeIfAbsent(split[1], s -> new ArrayList<>()).add(split[0]);
                });

        System.out.println(countPaths(new LinkedList<>(List.of("entry")), caves, false));
        System.out.println(countPaths(new LinkedList<>(List.of("entry")), caves, true));
    }

    private static int countPaths(Deque<String> path, Map<String, List<String>> caves, boolean allowTwice) {
        if ("exit".equals(path.peek())) {
            return 1;
        }
        AtomicInteger count = new AtomicInteger();
        caves.get(path.peek()).forEach(neighbour -> {
            if (StringUtils.isAllUpperCase(neighbour)) {
                path.push(neighbour);
                count.getAndAdd(countPaths(path, caves, allowTwice));
                path.remove();
            } else if (!path.contains(neighbour)) {
                path.push(neighbour);
                count.getAndAdd(countPaths(path, caves, allowTwice));
                path.remove();
            } else if (!"entry".equals(neighbour) && !"exit".equals(neighbour) && allowTwice) {
                path.push(neighbour);
                count.getAndAdd(countPaths(path, caves, false));
                path.remove();
            }
        });

        return count.get();
    }
}
