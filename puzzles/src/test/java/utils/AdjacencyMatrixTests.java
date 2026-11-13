package utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdjacencyMatrixTests {

    @Test
    void testsConstruction() {
        AdjacencyMatrix<String> adjMatrix = new AdjacencyMatrix<>(8);
        adjMatrix.connect("A", "B");
        adjMatrix.connect("A", "C");
        adjMatrix.connect("B", "D");
        adjMatrix.connect("B", "E");
        adjMatrix.connect("C", "F");
        assertTrue(adjMatrix.areDirectlyConnected("A", "B"));
        assertFalse(adjMatrix.areDirectlyConnected("A", "A"));
    }

    @Test
    void testPathsCount() {
        AdjacencyMatrix<String> adjMatrix = new AdjacencyMatrix<>(128);
        // A --> B --> D
        //   \     \-> E
        //    \-> C     \
        //         \------> F
        adjMatrix.connect("A", "B");
        adjMatrix.connect("A", "C");
        adjMatrix.connect("A", "CC");
        adjMatrix.connect("B", "D");
        adjMatrix.connect("B", "E");
        adjMatrix.connect("C", "F");

        adjMatrix.connect("CC", "F");
        adjMatrix.connect("E", "F");
        adjMatrix.connect("A", "F");

        {
            int count = adjMatrix.pathsCountWithMultiplication("A", "F");
            assertEquals(4, count);
        }
        {
            adjMatrix.compact();
            int count = adjMatrix.pathsCount("A", "F");
            assertEquals(4, count);
        }
    }
}
