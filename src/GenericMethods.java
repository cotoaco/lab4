import java.util.*;
import java.util.function.*;

public class GenericMethods {
    private String name;
    public GenericMethods() {
        this.name = "обобщённые методы";
    }
    public GenericMethods(String name) {
        this.name = name;
    }

    @SafeVarargs
    public static double findMax(Box<? extends Number>... boxes) {
        if(boxes.length == 0) {
            throw new IllegalArgumentException("нет коробок");
        }
        double max = Double.NEGATIVE_INFINITY;
        for (Box<? extends Number> box : boxes) {
            if(box == null || box.isEmpty()) {
                throw new IllegalArgumentException("коробка пуста");
            }
            double number = box.get().doubleValue();
            if(number > max) {
                max = number;
            }
        }
        return max;
    }

    public static <T, P> List<P> map(List<T> list, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static <T> T reduce(List<T> list, T identity, BinaryOperator<T> operator) {
        T result = identity;
        for (T item : list) {
            result = operator.apply(result, item);
        }
        return result;
    }

    public static <T, P> P collect(List<T> list, Supplier<P> supplier, BiConsumer<P, T> accumulator) {
        P result = supplier.get();
        for(T item : list) {
            accumulator.accept(result, item);
        }
        return result;
    }

    @Override
    public String toString() {
        return "название: " + name;
    }
}
