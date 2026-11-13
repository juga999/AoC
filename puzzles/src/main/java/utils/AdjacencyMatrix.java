package utils;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

public class AdjacencyMatrix<T> {

    protected final IntegerMatrix2D matrix;
    protected int nodesCount = 0;
    protected int edgesCount = 0;
    protected final Map<T, Integer> nodesMap = new HashMap<>();
    @Getter
    protected IntegerMatrix2D compactMatrix;

    public AdjacencyMatrix(int dimension) {
        matrix = new IntegerMatrix2D(dimension, dimension);
        matrix.fill(0);
    }

    public void connect(T nodeA, T nodeB) {
        int nodeAIndex = nodesMap.computeIfAbsent(nodeA, k -> nodesCount++);
        int nodeBIndex = nodesMap.computeIfAbsent(nodeB, k -> nodesCount++);
        matrix.put(nodeBIndex, nodeAIndex, 1);
        ++edgesCount;
    }

    public void compact() {
        compactMatrix = new IntegerMatrix2D(edgesCount, 3);
        int k = 0;
        for (int y = 0; y < matrix.getHeight(); y++) {
            for (int x = 0; x < matrix.getWidth(); x++) {
                if (matrix.get(x, y) != 0) {
                    compactMatrix.put(k, 0, y);
                    compactMatrix.put(k, 1, x);
                    compactMatrix.put(k, 2, matrix.get(x, y));
                    ++k;
                }
            }
        }
    }

    public boolean areDirectlyConnected(T nodeA, T nodeB) {
        return matrix.get(nodesMap.get(nodeB), nodesMap.get(nodeA)) == 1;
    }

    protected int pathsCount(int startIndex, int endIndex) {
        int count = 0;
        for (int i = 0; i < compactMatrix.width; i++) {
            int rowIndex = compactMatrix.get(i, 0);
            if (rowIndex == startIndex) {
                int neighborIndex = compactMatrix.get(i, 1);
                System.out.println("   " + rowIndex + " -> " + neighborIndex);
                if (neighborIndex == endIndex) {
                    ++count;
                } else {
                    count += pathsCount(neighborIndex, endIndex);
                }
            }
        }
        return count;
    }

    public int pathsCount(T nodeA, T nodeB) {
        if (compactMatrix == null) {
            throw new RuntimeException("No sparse matrix");
        }

        int startIndex = nodesMap.get(nodeA);
        int endIndex = nodesMap.get(nodeB);
        return pathsCount(startIndex, endIndex);
    }

    public int pathsCountWithMultiplication(T nodeA, T nodeB) {
        int count = 0;

        int startIndex = nodesMap.get(nodeA);
        int endIndex = nodesMap.get(nodeB);

        Integer[] endNodeVec = matrix.buildVector(matrix.getWidth(), 0);
        endNodeVec[endIndex] = 1;

        IntegerMatrix2D stepMatrix = new IntegerMatrix2D(matrix);
        IntegerMatrix2D workMatrix = new IntegerMatrix2D(matrix.getWidth(), matrix.getWidth());
        try (MatMulVulkan matmul = new MatMulVulkan(matrix.getWidth(), matrix.getWidth(), matrix.getWidth())) {
            for (int i = 0; i < matrix.getWidth(); i++) {
                IntegerMatrix2D.multiply(matmul, matrix, stepMatrix, workMatrix);
                stepMatrix.swapData(workMatrix);
                int[] v = stepMatrix.multiply(endNodeVec);
                count += v[startIndex];
            }
        }

        if (areDirectlyConnected(nodeA, nodeB)) {
            count += 1;
        }

        return count;
    }

    @Override
    public String toString() {
        return matrix.toString();
    }
}
