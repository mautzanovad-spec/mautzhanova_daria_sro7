package mautzhanova_daria_sro7;

public class Box<T> {
    private T item;

    public void set(T item) {
        this.item = item;
    }
    public T get() {
        return item;
    }
}
