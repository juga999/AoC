package aoc.y2026.day2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day2Tests {

    @Test
    void testPart1() {
        {
            Day2 day2 = new Day2();
            int result = day2.run1("input_simple.txt");
            assertEquals(16L, result);
        }
        {
            Day2 day2 = new Day2();
            int result = day2.run1("input.txt");
            assertEquals(3960L, result);
        }
    }

    @Test
    void testRearrange() {
        {
            Day2 day2 = new Day2();
            String r = day2.reArrange("roygbvroygbvroygbv");
            int result = day2.travel(r);
            assertEquals(103L, result);
        }
    }

    @Test
    void testPart2() {
        {
            Day2 day2 = new Day2();
            int result = day2.run2("input.txt");
            assertEquals(6445, result);
        }
    }
}
