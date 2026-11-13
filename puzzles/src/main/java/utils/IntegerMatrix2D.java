package utils;

public class IntegerMatrix2D extends Matrix2D<Integer> {

    public static IntegerMatrix2D from(String text) {
        return Matrix2D.from(text, IntegerMatrix2D::new, IntegerMatrix2D::put);
    }

    public IntegerMatrix2D(int width, int height) {
        super(Integer.class, width, height);
        fill(0);
    }

    public IntegerMatrix2D(IntegerMatrix2D other) {
        super(other);
    }

    public void swapData(IntegerMatrix2D other) {
        Integer[] tmpData = data;
        data = other.data;
        other.data = tmpData;
    }

    public void put(ValueWithCoord<String> valueWithCoord) {
        put(valueWithCoord.coord(), Integer.valueOf(valueWithCoord.value()));
    }

    public static IntegerMatrix2D multiply(IntegerMatrix2D matrix1, IntegerMatrix2D matrix2) {
        IntegerMatrix2D result = new IntegerMatrix2D(matrix1.getWidth(), matrix1.getHeight());
        multiply(matrix1, matrix2, result);
        return result;
    }

    public static void multiply(IntegerMatrix2D matrix1, IntegerMatrix2D matrix2, IntegerMatrix2D result) {
        for (int y = 0; y < matrix1.getHeight(); y++) {
            for (int x = 0; x < matrix2.getWidth(); x++) {
                int sum = 0;
                for (int k = 0; k < matrix1.getWidth(); k++) {
                    sum += matrix1.get(k, y) * matrix2.get(x, k);
                }
                result.put(x, y, sum);
            }
        }
    }

    public static void multiply(MatMulVulkan matMul, IntegerMatrix2D matrix1, IntegerMatrix2D matrix2, IntegerMatrix2D result) {
        matMul.compute(matrix1.getData(), matrix2.getData(), result.getData());
    }

    public int[] multiply(Integer[] vec) {
        int[] result = new int[getHeight()];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                result[y] += data[y * width + x] * vec[x];
            }
        }
        return result;
    }
}
