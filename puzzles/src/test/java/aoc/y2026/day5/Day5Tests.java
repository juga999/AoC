package aoc.y2026.day5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day5Tests {

    @Test
    void testParse() {
        Day5 day5 = new Day5();
        {
            int res = day5.pushButtons("[9] [oct] [bksp]", -1);
            assertEquals(1, res);
        }
        {
            int res = day5.pushButtons("[9] [/2] [/2]", -1);
            assertEquals(2, res);
        }
        {
            int res = day5.pushButtons("[9] [oct] [/2]", -1);
            assertEquals(5, res);
        }
    }

    @Test
    void testPart1() {
        Day5 day5 = new Day5();
        {
            int res = day5.run1("[9] [*9] [/2] [1->9] [oct] [bksp]");
            assertEquals(4268, res);
        }
        {
            int res = day5.run1("[oct] [0->7] [1->9] [bksp] [*9] [/2] [4] [9] [*8]");
            assertEquals(29137, res);
        }
    }

    @Test
    void testPart2() {
        Day5 day5 = new Day5();
        {
            int res = day5.run2("[9] [*9] [/2] [1->9] [oct] [bksp]");
            assertEquals(35332647, res);
        }
        {
            int res = day5.run2("[oct] [0->7] [1->9] [bksp] [*9] [/2] [4] [9] [*8]");
            assertEquals(39690633, res);
        }
    }
}
