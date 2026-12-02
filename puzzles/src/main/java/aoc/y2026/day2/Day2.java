package aoc.y2026.day2;

import aoc.Day;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day2 extends Day {

    static final String SEQUENCE = "roygbv";

    public int moveTo(int fromPos, char dest) {
        int loc = SEQUENCE.indexOf(dest, fromPos % 6 + 1);
        if (loc >= 0) {
            return loc - fromPos % 6;
        } else {
            int loopedLoc = SEQUENCE.indexOf(dest) + 6;
            return loopedLoc - fromPos % 6;
        }
    }

    public String reArrange(String data) {
        Map<Character, Long> countMap = data.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        StringBuilder builder = new StringBuilder();
        for (Character c : List.of('r', 'v', 'b', 'g', 'y', 'o')) {
            builder.repeat(c, countMap.getOrDefault(c, 0L).intValue());
        }
        return builder.toString();
    }

    public int travel(String data) {
        char[] instructions = data.toCharArray();
        int location = 0;
        for (char instruction : instructions) {
            int d = moveTo(location, instruction);
            location += d;
        }
        return location;
    }

    public int run1(String dataPath) {
        String data = Day.getInputDataLines("2026", getClass(), dataPath).getFirst();
        return travel(data);
    }

    public int run2(String dataPath) {
        String data = Day.getInputDataLines("2026", getClass(), dataPath).getFirst();
        return travel(reArrange(data));
    }
}
