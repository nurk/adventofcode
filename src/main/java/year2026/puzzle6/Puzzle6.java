package year2026.puzzle6;

import org.apache.commons.collections4.IteratorUtils;
import org.apache.commons.collections4.iterators.PermutationIterator;
import org.javatuples.Pair;
import util.Utils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Part A: 1249
 * Part B: 30,52
 */
public class Puzzle6 {
    static void main() {
        List<Light> lights = Utils.getInput("2026/input6.txt", Light::new);

        Map<Integer, Light> lightMap = new HashMap<>();
        // make sure each light exists.
        lights.stream()
                .flatMap(l -> l.getAdjacentLights().stream())
                .forEach(id -> lightMap.put(id, new Light(id)));

        // replace default lights with actual input lights
        lights.forEach(light -> lightMap.put(light.getId(), light));

        // normalize adjacent lights
        lightMap.values().forEach(light -> light.postConstruct(lightMap));

        List<Light> corners = lightMap.values().stream().filter(Light::isCorner).toList();

        partA(lightMap, corners);
        partB(lightMap, corners);
    }

    private static void partB(Map<Integer, Light> lightMap, List<Light> corners) {
        List<List<Integer>> permutations = new ArrayList<>();
        IteratorUtils.stream(new PermutationIterator<>(List.of(0, 1, 2, 3)))
                .forEach(permutations::add);

        for (List<Integer> permutation : permutations) {
            try {
                addCoordinates(lightMap, corners, permutation);
                break;
            } catch (RuntimeException e) {
                // ignore
            }
        }

        System.out.println("Part B: " + lightMap.get(2026).getRow() + "," + lightMap.get(2026).getCol());
    }

    private static void partA(Map<Integer, Light> lightMap, List<Light> corners) {
        List<Light> candidates = lightMap.values().stream().filter(l -> l.getNormalizedAdjacentLights().size() == 4).toList();

        Light centerLight = null;
        for (Light candidate : candidates) {
            Set<Integer> distanceToConers = corners.stream()
                    .map(corner -> candidate.shortestPathTo(corner.getId(), lightMap).getValue0())
                    .collect(Collectors.toSet());

            if (distanceToConers.size() == 1) {
                centerLight = candidate;
                break;
            }
        }

        if (centerLight == null) {
            throw new RuntimeException("No center light found");
        }

        System.out.println("Part A: " + centerLight.getId());
    }

    private static void addCoordinates(Map<Integer, Light> lightMap, List<Light> corners, List<Integer> order) {
        Light topLeft = corners.get(order.get(0));
        Light topRight = corners.get(order.get(1));
        Light bottomLeft = corners.get(order.get(2));
        Light bottomRight = corners.get(order.get(3));

        // validate corners
        if (!(topLeft.shortestPathTo(topRight.getId(), lightMap).getValue0().equals(
                bottomLeft.shortestPathTo(bottomRight.getId(), lightMap).getValue0()) &&
                topLeft.shortestPathTo(bottomLeft.getId(), lightMap).getValue0().equals(
                        topRight.shortestPathTo(bottomRight.getId(), lightMap).getValue0()))) {
            throw new RuntimeException("Corners are not valid");
        }

        List<Integer> topLeftToTopRight = topLeft.shortestPathTo(topRight.getId(), lightMap).getValue1();
        topLeftToTopRight.forEach(id -> {
            Light light = lightMap.get(id);
            light.setRow(0);
            light.setCol(light.shortestPathTo(topLeft.getId(), lightMap).getValue0());
        });

        List<Integer> topLeftToBottomLeft = topLeft.shortestPathTo(bottomLeft.getId(), lightMap).getValue1();
        topLeftToBottomLeft.forEach(id -> {
            Light light = lightMap.get(id);
            light.setRow(light.shortestPathTo(topLeft.getId(), lightMap).getValue0());
            light.setCol(0);
        });

        List<Integer> bottomLeftToBottomRight = bottomLeft.shortestPathTo(bottomRight.getId(), lightMap).getValue1();
        bottomLeftToBottomRight.forEach(id -> {
            Light light = lightMap.get(id);
            light.setRow(bottomLeft.getRow());
            light.setCol(light.shortestPathTo(bottomLeft.getId(), lightMap).getValue0());
        });

        List<Integer> topRightToBottomRight = topRight.shortestPathTo(bottomRight.getId(), lightMap).getValue1();
        topRightToBottomRight.forEach(id -> {
            Light light = lightMap.get(id);
            light.setRow(light.shortestPathTo(topRight.getId(), lightMap).getValue0());
            light.setCol(topRight.getCol());
        });

        for (int row = topLeft.getRow() + 1; row < bottomLeft.getRow(); row++) {
            Light startOfRow = findAtCoordinates(lightMap, row, topLeft.getCol());
            Light endOfRow = findAtCoordinates(lightMap, row, topRight.getCol());

            int finalRow = row;
            startOfRow.shortestPathTo(endOfRow.getId(), lightMap).getValue1().forEach(id -> {
                Light light = lightMap.get(id);
                light.setRow(finalRow);
                light.setCol(light.shortestPathTo(startOfRow.getId(), lightMap).getValue0());
            });
        }

//        Pair<Integer, Pair<Integer, Integer>> validationPointOne = Pair.with(1, Pair.with(11, 20));
//        Pair<Integer, Pair<Integer, Integer>> validationPointTwo = Pair.with(2, Pair.with(10, 22));
//        Pair<Integer, Pair<Integer, Integer>> validationPointThree = Pair.with(3, Pair.with(12, 20));

        Pair<Integer, Pair<Integer, Integer>> validationPointOne = Pair.with(1, Pair.with(47, 30));
        Pair<Integer, Pair<Integer, Integer>> validationPointTwo = Pair.with(2, Pair.with(29, 59));
        Pair<Integer, Pair<Integer, Integer>> validationPointThree = Pair.with(3, Pair.with(56, 35));

        Pair<Integer, Integer> diffValidationPointOne = Pair.with(
                lightMap.get(validationPointOne.getValue0()).getRow() - validationPointOne.getValue1().getValue0(),
                lightMap.get(validationPointOne.getValue0()).getCol() - validationPointOne.getValue1().getValue1()
        );
        Pair<Integer, Integer> diffValidationPointTwo = Pair.with(
                lightMap.get(validationPointTwo.getValue0()).getRow() - validationPointTwo.getValue1().getValue0(),
                lightMap.get(validationPointTwo.getValue0()).getCol() - validationPointTwo.getValue1().getValue1()
        );
        Pair<Integer, Integer> diffValidationPointThree = Pair.with(
                lightMap.get(validationPointThree.getValue0()).getRow() - validationPointThree.getValue1().getValue0(),
                lightMap.get(validationPointThree.getValue0()).getCol() - validationPointThree.getValue1().getValue1()
        );

        if (!diffValidationPointOne.equals(diffValidationPointTwo) || !diffValidationPointOne.equals(diffValidationPointThree)) {
            throw new RuntimeException("Validation Coordinates are not valid");
        }

        //normalize
        int rowOffset = Math.abs(diffValidationPointOne.getValue0());
        int colOffset = Math.abs(diffValidationPointOne.getValue1());

        for (Light light : lightMap.values()) {
            light.setRow(light.getRow() + rowOffset);
            light.setCol(light.getCol() + colOffset);
        }
    }

    private static Light findAtCoordinates(Map<Integer, Light> lightMap, int row, int col) {
        return lightMap.values().stream()
                .filter(light -> light.getRow() != null && light.getCol() != null && light.getRow() == row && light.getCol() == col)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No light found at coordinates: " + row + ", " + col));
    }
}
