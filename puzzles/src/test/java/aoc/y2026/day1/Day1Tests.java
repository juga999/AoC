package aoc.y2026.day1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day1Tests {

    @Test
    void testPart1() {
        {
            Day1 day1 = new Day1();
            long result = day1.run1("input_simple.txt");
            assertEquals(186276L, result);
        }
        {
            Day1 day1 = new Day1();
            long result = day1.run1("input.txt");
            assertEquals(239018234L, result);
        }
    }

    @Test
    void testPart2() {
        {
            Day1 day1 = new Day1();
            long result = day1.run2("input_simple.txt");
            assertEquals(193050L, result);
        }
        {
            Day1 day1 = new Day1();
            long result = day1.run2("input.txt");
            assertEquals(136246968L, result);
        }
    }
}
