package aoc.y2026.day4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day4Tests {

    @Test
    void testPart1() {
        {
            Day4 day4 = new Day4();
            int count = day4.run1("input_simple.txt");
            assertEquals(16, count);
        }
        {
            Day4 day4 = new Day4();
            int count = day4.run1("input.txt");
            assertEquals(7924, count);
        }
    }

    @Test
    void testPart2() {
        {
            Day4 day4 = new Day4();
            int count = day4.run2("input_simple_2.txt");
            assertEquals(16, count);
        }
        {
            Day4 day4 = new Day4();
            int count = day4.run2("input.txt");
            assertEquals(1872, count);
        }
    }
}
