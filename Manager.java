package bt01;

public interface Manager<T> {
    void add(T item);
    void remove(T item);
    void display();
    void find(int index);
    void filter(int index);
}
