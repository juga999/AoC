package aoc;

import lombok.Getter;

import java.lang.reflect.Array;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public abstract class Matrix2D<T> {

    public record Location (int r, int c) {}

    @Getter
    public enum Direction {
        LEFT(-1, 0),
        RIGHT(1, 0),
        UP(0, -1),
        DOWN(0, 1),
        UP_RIGHT(1, -1),
        UP_LEFT(-1, -1),
        DOWN_RIGHT(1, 1),
        DOWN_LEFT(-1, 1);

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        private final int dx;
        private final int dy;
    }

    public static final Set<Direction> L_R_U_D_DIRS = Set.of(
            Matrix2D.Direction.LEFT, Matrix2D.Direction.RIGHT,
            Matrix2D.Direction.UP, Matrix2D.Direction.DOWN);

    @Getter
    protected final int width;
    @Getter
    protected final int height;

    protected final T[][] data;

    public Matrix2D(Class<T> klass, int width, int height) {
        this.width = width;
        this.height = height;
        data = (T[][]) Array.newInstance(klass, height, width);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                builder.append(data[r][c]).append(' ');
            }
            builder.append('\n');
        }
        return builder.toString();
    }

    public T get(Location loc) {
        return data[loc.r()][loc.c()];
    }

    public T get(int r, int c) {
        return data[r][c];
    }

    public void put(T value, Location loc) {
        put(value, loc.r(), loc.c());
    }

    public void put(T value, int r, int c) {
        data[r][c] = value;
    }

    public void fill(T value) {
        locations().forEach(l -> put(value, l));
    }

    public void fill(T value, Iterable<Location> locations) {
        locations.forEach(l -> put(value, l));
    }

    public Stream<Location> locations() {
        return IntStream.range(0, height)
                .boxed()
                .flatMap(row -> IntStream.range(0, width)
                        .mapToObj(col -> new Location(row, col)));
    }

    public Stream<Location> locations(Predicate<T> predicate) {
        return IntStream.range(0, height)
                .boxed()
                .flatMap(row -> IntStream.range(0, width)
                        .mapToObj(col -> new Location(row, col)))
                .filter(l -> predicate.test(get(l)));
    }

    public Location findFirst(T item) {
        return locations()
                .filter(l -> Objects.equals(get(l), item))
                .findFirst()
                .orElse(null);
    }
}
