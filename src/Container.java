public class Container<T> {
    private T value;

    public void save(T value) {
        this.value = value;
    }
    public T retrieve() {
        return value;
    }
}
