public class Storage<T> {
    private final T value;
    public Storage(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public T getOrElse(T alternative) {
        if(value == null) {
            return alternative;
        }
        return value;
    }

    @Override
    public String toString() {
        return "значение: " + value;
    }
}
