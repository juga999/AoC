package aoc.y2026.day4;

import aoc.Day;

import java.util.Arrays;
import java.util.List;

public class Day4 extends Day {

    public boolean isPeriodic(String data, int len) {
        char[] sequence = new char[len];
        Arrays.fill(sequence, '?');
        for (int i = 0; i < data.length(); ++i) {
            char charInSequence = sequence[i % len];
            char charInData = data.charAt(i);
            if (charInSequence == '?') {
                sequence[i % len] = charInData;
            } else if (charInData != '?' && charInSequence != charInData) {
                return false;
            }
        }
        return true;
    }

    public int countInstructions(String data) {
        for (int k = 1; k < data.length(); ++k) {
            if (isPeriodic(data, k)) {
                return k;
            }
        }
        return data.length();
    }

    public int run1(String dataPath) {
        int count = 0;
        List<String> lines = Day.getInputDataLines("2026", getClass(), dataPath);
        for (String line : lines) {
            count += countInstructions(line);
        }
        return count;
    }

    public int run2(String dataPath) {
        List<String> lines = Day.getInputDataLines("2026", getClass(), dataPath);
        String data = String.join("", lines);
        return countInstructions(data);
    }
}
