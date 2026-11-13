package aoc.twentyfive.day6;

import aoc.CharMatrix2D;
import aoc.Day;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day6 {

    public long run1(String dataPath) {
        long[] result = {0L};
        Map<Integer, Deque<Long>> values = new HashMap<>();
        Day.getInputDataStream("2025", getClass(), dataPath).forEach(l -> {
            String[] data = l.stripLeading().split("\\s+");
            for (int i = 0; i < data.length; i++) {
                if ("*".equals(data[i])) {
                    result[0] += values.get(i).stream().reduce((n1, n2) -> n1 * n2).get();
                } else if ("+".equals(data[i])) {
                    result[0] += values.get(i).stream().reduce(Long::sum).get();
                } else {
                    Deque<Long> numbers = values.computeIfAbsent(i, (k) -> new ArrayDeque<>());
                    numbers.add(Long.parseLong(data[i]));
                }
            }
        });
        return result[0];
    }

    public long run2(String dataPath) {
        List<String> data = Day.getInputDataLines("2025", getClass(), dataPath);
        CharMatrix2D matrix = new CharMatrix2D(data);
        long total = 0L;
        List<Long> numbers = new ArrayList<>();
        for (int w = matrix.getWidth() - 1; w >= 0; w--) {
            List<String> digits = new ArrayList<>();
            for (int h = 0; h < matrix.getHeight(); h++) {
                char c = matrix.get(h, w);
                if (c == '*') {
                    if (!digits.isEmpty()) {
                        numbers.add(Long.parseLong(String.join("", digits)));
                    }
                    total += numbers.stream().reduce((n1, n2) -> n1 * n2).get();
                    numbers.clear();
                    digits.clear();
                } else if (c == '+') {
                    if (!digits.isEmpty()) {
                        numbers.add(Long.parseLong(String.join("", digits)));
                    }
                    total += numbers.stream().reduce(Long::sum).get();
                    numbers.clear();
                    digits.clear();
                } else if (c != '_') {
                    digits.add(""+c);
                }
            }
            if (!digits.isEmpty()) {
                numbers.add(Long.parseLong(String.join("", digits)));
            }
        }
        return total;
    }
}
