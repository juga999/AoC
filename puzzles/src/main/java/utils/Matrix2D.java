package utils;

import lombok.Getter;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;

public class Matrix2D<T> {

    public record Coord (int x, int y) {}

    public record ValueWithCoord<T>(T value, Coord coord) {}

    @Getter
    protected final int width;
    @Getter
    protected final int height;

    protected final Class<T> valueKlass;
    @Getter
    protected T[] data;

    public static <T> ValueWithCoord<T> newValueWithCoord(T value, int x, int y) {
        return new ValueWithCoord<>(value, new Coord(x, y));
    }

    public static <M> M from(String text,
                             BiFunction<Integer, Integer, M> factory,
                             BiConsumer<M, ValueWithCoord<String>> setter) {
        String[] rows = text.split("\\s*\\|\\s*");
        int height = rows.length;
        int width = rows[0].split("\\s+").length;
        M matrix = factory.apply(width, height);
        for (int y = 0; y < height; y++) {
            String[] values = rows[y].split("\\s+");
            for (int x = 0; x < values.length; x++) {
                setter.accept(matrix, newValueWithCoord(values[x], x, y));
            }
        }
        return matrix;
    }

    @SuppressWarnings("unchecked")
    public Matrix2D(Class<T> klass, int width, int height) {
        this.width = width;
        this.height = height;
        this.valueKlass = klass;
        this.data = (T[]) Array.newInstance(klass, height * width);
    }

    public Matrix2D(Matrix2D<T> other) {
        this.width = other.width;
        this.height = other.height;
        this.valueKlass = other.valueKlass;
        this.data = Arrays.copyOf(other.data, height * width);
    }

    public boolean isValid(Coord coord) {
        if (coord == null) {
            return false;
        }
        return (coord.x() >= 0 && coord.x() < width
                && coord.y() >= 0 && coord.y() < height);
    }

    public boolean areValid(Coord... coords) {
        for (Coord c : coords) {
            if (!isValid(c)) {
                return false;
            }
        }
        return true;
    }

    public T get(Coord coord) {
        return get(coord.x(), coord.y());
    }

    public T get(int x, int y) {
        return data[y * width + x];
    }

    public void put(Coord coord, T value) {
        put(coord.x(), coord.y(), value);
    }

    public void put(int x, int y, T value) {
        data[y * width + x] = value;
    }

    public void update(Coord coord, UnaryOperator<T> updateFct) {
        update(coord.x(), coord.y(), updateFct);
    }

    public void update(int x, int y, UnaryOperator<T> updateFct) {
        T oldValue = get(x, y);
        T newValue = updateFct.apply(oldValue);
        put(x, y, newValue);
    }

    public void fill(T value) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                data[y * width + x] = value;
            }
        }
    }

    public void forEachValue(Consumer<T> consumer) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                consumer.accept(data[y * width + x]);
            }
        }
    }

    public void forEachValueWithCoord(Consumer<ValueWithCoord<T>> consumer) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                consumer.accept(new ValueWithCoord<T>(data[y * width + x], new Coord(x, y)));
            }
        }
    }

    public List<Coord> locate(T value) {
        List<Coord> coords = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (Objects.equals(data[y * width + x], value)) {
                    coords.add(new Coord(x, y));
                }
            }
        }
        return coords;
    }

    @SuppressWarnings("unchecked")
    public T[] buildVector(int dimension, T fillValue) {
        T[] vec = (T[])Array.newInstance(valueKlass, dimension);
        Arrays.fill(vec, fillValue);
        return vec;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                builder.append(data[y * width + x]).append(' ');
            }
            builder.append('\n');
        }
        return builder.toString();
    }

}
