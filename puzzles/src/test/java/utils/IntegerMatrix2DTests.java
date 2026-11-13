package utils;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntegerMatrix2DTests {

    @Test
    void testsConstruction() {
        IntegerMatrix2D matrix1 = IntegerMatrix2D.from("1 2 | 3 4");
        IntegerMatrix2D matrix2 = IntegerMatrix2D.from("5 6 | 7 8");
        {
            IntegerMatrix2D product = IntegerMatrix2D.multiply(matrix1, matrix2);
            System.out.println("Result:");
            System.out.println(product);
            assertEquals(50, product.get(1, 1));
        }
        {
            try (MatMulVulkan matmul = new MatMulVulkan(2, 2, 2)) {
                IntegerMatrix2D product = new IntegerMatrix2D(2, 2);
                IntegerMatrix2D.multiply(matmul, matrix1, matrix2, product);
                System.out.println("Result:");
                System.out.println(product);
                assertEquals(50, product.get(1, 1));
            }
        }

        IntegerMatrix2D matrix3 = IntegerMatrix2D.from("""
                1 2 3 |
                4 5 6
                """);
        Integer[] vec = new Integer[]{7, 8, 9};
        int[] result = matrix3.multiply(vec);
        System.out.println(Arrays.toString(result));
        assertEquals(2, result.length);
        assertEquals(50, result[0]);
        assertEquals(122, result[1]);
    }

}
