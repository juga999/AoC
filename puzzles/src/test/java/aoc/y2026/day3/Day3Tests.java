package aoc.y2026.day3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day3Tests {

    @Test
    void testPart1() {
        Day3 day3 = new Day3();
        int count = day3.run1("input.txt");
        assertEquals(273, count);
    }

    @Test
    void testPart2() {
        Day3 day3 = new Day3();
        int count = day3.run2("input.txt");
        assertEquals(972, count);
    }
}
