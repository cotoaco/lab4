public class Box<T> {
    private T value;
    private boolean filled;

    public Box() {
        this.value = null;
        this.filled = false;
    }

    public Box(T value) {
        this.value = value;
        this.filled = true;
    }

    public boolean isEmpty() {
        return !filled;
    }

    public void put(T value) {
        if(filled) {
            throw new IllegalStateException("Коробка уже заполнена");
        }
        this.value = value;
        this.filled = true;
    }
    public T get() {
        if(!filled) {
            throw new IllegalStateException("Коробка пуста");
        }
        return value;
    }

    public T remove() {
        if(!filled) {
            throw new IllegalStateException("Коробка пуста");
        }
        T result = value;
        value = null;
        filled = false;
        return result;
    }

    @Override
    public String toString() {
        return "значение: " + value + "заполнена : " + filled;
    }
}
