package aoc.y2026.day5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5 {

    public int pushButtons(String displayed, List<String> instructions, int maxDigits) {
        int displayedAsInt = Integer.parseInt(displayed);
        for (String rawInstruction : instructions) {
            String prevDisplayed = displayed;
            String instruction = rawInstruction.replaceAll("[\\[\\]]", "");
            if (instruction.contains("*")) {
                int v = Integer.parseInt(instruction.substring(1));
                displayed = Integer.toString(displayedAsInt * v);
            } else if (instruction.contains("/")) {
                int v = Integer.parseInt(instruction.substring(1));
                displayed = Integer.toString(displayedAsInt / v);
            } else if (instruction.contains("->")) {
                String[] values = instruction.split("->");
                displayed = displayed.replace(values[0], values[1]);
            } else if (instruction.contains("oct")) {
                displayed = Integer.toOctalString(displayedAsInt);
            } else if (instruction.contains("bksp")) {
                if (displayed.length() > 1) {
                    displayed = displayed.substring(0, displayed.length() - 1);
                } else {
                    displayed = "0";
                }
            } else {
                if (displayed.equals("0")) {
                    displayed = instruction;
                } else {
                    displayed += instruction;
                }
            }
            if (maxDigits > 0 && displayed.length() > maxDigits) {
                displayed = prevDisplayed;
            }
            displayedAsInt = Integer.parseInt(displayed);
        }
        return displayedAsInt;
    }

    public int pushButtons(String input, int maxDigits) {
        List<String> instructions = Arrays.stream(input.split(" ")).toList();
        return pushButtons("0", instructions, maxDigits);
    }

    public void run(List<String> buttons, List<String> sequence, int maxSeqLen, int maxDigits, Set<Integer> values) {
        for (int i = 0; i < buttons.size(); i++) {
            List<String> nextSequence = new ArrayList<>(sequence);
            nextSequence.add(buttons.get(i));
            values.add(pushButtons("0", nextSequence, maxDigits));
            if (nextSequence.size() < maxSeqLen) {
                run(buttons, nextSequence, maxSeqLen, maxDigits, values);
            }
        }
    }

    public int run1(String input) {
        Set<Integer> values = new HashSet<>();
        List<String> buttons = List.of(input.split(" "));
        run(buttons, new ArrayList<>(), 3, -1, values);
        return values.stream().mapToInt(Integer::intValue).sum();
    }

    public int run2(String input) {
        List<String> buttons = List.of(input.split(" "));
        Set<Integer> numbers = new HashSet<>();
        List<Integer> numbersToVisit = new ArrayList<>();
        numbersToVisit.add(0);
        for (int i = 0; i < numbersToVisit.size(); ++i) {
            Integer currentNumber = numbersToVisit.get(i);
            for (String button : buttons) {
                int value = pushButtons(currentNumber.toString(), List.of(button), 4);
                if (numbers.add(value)) {
                    numbersToVisit.add(value);
                }
            }
        }
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}
