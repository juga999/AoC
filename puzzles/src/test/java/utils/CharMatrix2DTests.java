package utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class CharMatrix2DTests {

    @Test
    void testConstruction() {
        CharMatrix2D matrix = CharMatrix2D.from("""
                . . . o |
                . o . .
                """);
        assertEquals('.', matrix.get(0, 0));
        assertEquals('o', matrix.get(1, 1));
    }

    @Test
    void testFindStartingFromCoord() {
        CharMatrix2D matrix = CharMatrix2D.from("""
                . . . o |
                . o . .
                """);
        {
            Matrix2D.Coord match = matrix.findStartingFromCoord(
                    new Matrix2D.Coord(1, 0),
                    CharMatrix2D.Direction.DOWN, 'o');
            assertNotNull(match);
        }
        {
            Matrix2D.Coord match = matrix.findStartingFromCoord(
                    new Matrix2D.Coord(3, 0),
                    CharMatrix2D.Direction.DOWN, 'o');
            assertNull(match);
        }
    }
}
