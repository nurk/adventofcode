package year2026.puzzle6;

import lombok.Getter;
import lombok.Setter;
import org.javatuples.Pair;

import java.util.*;
import java.util.stream.Stream;

public class Light {
    @Getter
    private final int id;
    @Getter
    private final List<Integer> adjacentLights;
    @Getter
    private final Set<Integer> normalizedAdjacentLights = new HashSet<>();
    @Getter
    private boolean isCorner = false;
    @Getter
    @Setter
    private Integer row, col;

    public Light(String input) {
        String[] split = input.split("-");
        this.id = Integer.parseInt(split[0]);
        this.adjacentLights = Stream.of(split[1].split(",")).map(Integer::parseInt).toList();
    }

    public Light(int id) {
        this.id = id;
        this.adjacentLights = List.of();
    }

    public void postConstruct(Map<Integer, Light> lightMap) {
        normalizedAdjacentLights.addAll(adjacentLights);

        for (Light light : lightMap.values()) {
            if (light.adjacentLights.contains(this.id)) {
                normalizedAdjacentLights.add(light.id);
            }
        }

        if (normalizedAdjacentLights.size() == 2) {
            isCorner = true;
        }
    }

    public Pair<Integer, List<Integer>> shortestPathTo(int id, Map<Integer, Light> lightMap) {
        Deque<Pair<Integer, Integer>> queue = new ArrayDeque<>();
        queue.addLast(Pair.with(this.id, 0));

        Map<Integer, Pair<Integer, List<Integer>>> costSoFar = new HashMap<>();
        costSoFar.put(this.id, Pair.with(0, List.of(this.id)));

        while (!queue.isEmpty()) {
            Pair<Integer, Integer> current = queue.pop();

            if (current.getValue0() == id) {
                break;
            }

            int currentCost = costSoFar.get(current.getValue0()).getValue0();
            int newCost = currentCost + 1;

            for (Integer next : lightMap.get(current.getValue0()).getNormalizedAdjacentLights()) {
                if (!costSoFar.containsKey(next) || newCost < costSoFar.get(next).getValue0()) {
                    costSoFar.put(next,
                            Pair.with(newCost,
                                    Stream.concat(costSoFar.get(current.getValue0()).getValue1().stream(), Stream.of(next)).toList()));
                    queue.addLast(Pair.with(next, newCost));
                }
            }
        }

        return costSoFar.getOrDefault(id, Pair.with(Integer.MAX_VALUE, List.of()));
    }

    @Override
    public String toString() {
        return "Light{" +
                "id=" + id +
                ", adjacentLights=" + adjacentLights +
                ", normalizedAdjacentLights=" + normalizedAdjacentLights +
                ", isCorner=" + isCorner +
                ", row=" + row +
                ", col=" + col +
                '}';
    }
}
