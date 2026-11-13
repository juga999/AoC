package aoc.twentyfive.day6;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day6Tests {

    @Test
    void testPart1() {
        {
            Day6 day6 = new Day6();
            long result = day6.run1("input_simple.txt");
            assertEquals(4277556L, result);
        }
        {
            Day6 day6 = new Day6();
            long result = day6.run1("input.txt");
            assertEquals(5346286649122L, result);
        }
    }

    @Test
    void testPart2() {
        {
            Day6 day6 = new Day6();
            long result = day6.run2("input_simple.txt");
            assertEquals(3263827L, result);
        }
        {
            Day6 day6 = new Day6();
            long result = day6.run2("input_simple2.txt");
            assertEquals(741L+771L+7685L, result);
        }
        {
            Day6 day6 = new Day6();
            long result = day6.run2("input.txt");
            assertEquals(10389131401929L, result);
        }
    }
}
