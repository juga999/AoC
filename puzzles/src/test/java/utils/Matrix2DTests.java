package utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Matrix2DTests {

    @Test
    void testsConstruction() {
        Matrix2D<Long> matrix = new Matrix2D<>(Long.class, 4, 4);
        matrix.fill(123L);
        matrix.put(1, 0, 555L);
        System.out.println(matrix);
        assertEquals(123L, matrix.get(0, 1));
        assertEquals(555L, matrix.get(1, 0));

        Matrix2D<Long> otherMatrix = new Matrix2D<>(matrix);
        assertEquals(555L, otherMatrix.get(1, 0));
    }

}
