package aoc.y2025.day8;

import aoc.Day;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class Day8 extends Day {

    public record Coordinates(int x, int y, int z) {}

    public record BoxConnection(int i, int j, double distance) {
        @Override
        public boolean equals(Object o) {
            if (o instanceof BoxConnection(int i1, int j1, double distance)) {
                return (i == i1 && j == j1) || (i == j1 && j == i1);
            } else {
                return false;
            }
        }

        @Override
        public int hashCode() {
            if (i < j) {
                return Objects.hash(i, j);
            } else {
                return Objects.hash(j, i);
            }
        }
    }

    protected List<Coordinates> coordinatesList = new ArrayList<>();

    protected List<BoxConnection> connections = new ArrayList<>();

    protected List<Set<Integer>> circuits = new ArrayList<>();

    protected void merge(Set<Integer> s1, Set<Integer> s2) {
        if (!s1.isEmpty() && !s2.isEmpty()) {
            Set<Integer> intersect = new HashSet<>(s1);
            intersect.retainAll(s2);
            if (!intersect.isEmpty()) {
                s1.addAll(s2);
                s2.clear();
            }
        }
    }

    protected double distance(Coordinates c1, Coordinates c2) {
        long d1 = (c1.x() - c2.x());
        long d2 = (c1.y() - c2.y());
        long d3 = (c1.z() - c2.z());
        long d = d1 * d1 + d2 * d2 + d3 * d3;
        return Math.sqrt(d * 1.0f);
    }

    public void run1(String dataPath) {
        List<String> data = Day.getInputDataLines("2025", getClass(), dataPath);
        for (String line : data) {
            List<Integer> coordinates = Arrays.stream(line.split(",")).map(l -> Integer.valueOf(l.trim())).toList();
            coordinatesList.add(new Coordinates(coordinates.get(0), coordinates.get(1), coordinates.get(2)));
        }

        for (int i = 0; i < coordinatesList.size(); i++) {
            for (int j = i + 1; j < coordinatesList.size(); j++) {
                double d = distance(coordinatesList.get(i), coordinatesList.get(j));
                connections.add(new BoxConnection(i, j, d));
            }
        }

        connections.sort(Comparator.comparingDouble(BoxConnection::distance));
        for (int k = 0; k < 10; ++k) {
            Set<Integer> circuit = new HashSet<>();
            circuit.add(connections.get(k).i());
            circuit.add(connections.get(k).j());
            circuits.add(circuit);
        }

        for (int i = 0; i < circuits.size() - 1; ++i) {
            for (int j = i + 1; j < circuits.size(); ++j) {
                merge(circuits.get(i), circuits.get(j));
            }
        }

        return;
    }

    String str(int i) {
        return "@"+ i + ":" + coordinatesList.get(i).toString();
    }
}
