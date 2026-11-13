package aoc.y2025.day7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day7Tests {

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
            assertEquals(43560947406326L, count); // 3110 to low
        }
    }

}
