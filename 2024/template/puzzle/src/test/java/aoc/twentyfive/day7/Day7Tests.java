package aoc.twentyfive.day7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day7Tests {

    @Test
    void testPart1() {
        {
            Day7 day7 = new Day7();
            long count = day7.run1("input_simple.txt");
            assertEquals(21, count);
        }
        {
            Day7 day7 = new Day7();
            long count = day7.run1("input.txt");
            assertEquals(1615L, count);
        }
    }

    @Test
    void testPart2() {
        {
            Day7 day7 = new Day7();
            long count = day7.run2("input_simple.txt");
            assertEquals(40L, count);
        }
        {
            Day7 day7 = new Day7();
            long count = day7.run2("input.txt");
            assertEquals(0L, count); // 3110 to low
        }
    }
}
