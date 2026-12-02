package aoc.y2026.day1;

import aoc.Day;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 extends Day {

    protected long run(List<String> data, Comparator<Long> comparator) {
        return data.stream()
                .map(Long::parseLong)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(comparator))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    public long run1(String dataPath) {
        List<String> data = Day.getInputDataLines("2026", getClass(), dataPath);
        return run(data, Comparator.reverseOrder());
    }

    public long run2(String dataPath) {
        List<String> data = Day.getInputDataLines("2026", getClass(), dataPath);
        return run(data, Comparator.naturalOrder());
    }
}
