package praktika23.task1;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

public class ArrayQueue {
    // head - индекс начала очереди
    // size - число элементов
    // После конца массива продолжаем с начала
    private Object[] items = new Object[4];
    private int head;
    private int size;

    // Добавляет элемент в конец
    public void enqueue(Object value) {
        Objects.requireNonNull(value, "Нельзя добавить null.");
        if (size == items.length) {
            Object[] larger = new Object[items.length * 2];
            for (int i = 0; i < size; i++) {
                larger[i] = items[(head + i) % items.length];
            }
            items = larger;
            head = 0;
        }

        items[(head + size) % items.length] = value;
        size++;
    }

    // возвращает первый элемент без удаления
    public Object element() {
        if (isEmpty()) {
            throw new NoSuchElementException("Очередь пуста.");
        }
        return items[head];
    }




    // Удаляет и возвращает первый элемент
    // Размер уменьшается на один
    public Object dequeue() {
        Object first = element();
        items[head] = null;
        head = (head + 1) % items.length;
        size--;
        return first;
    }
    // количество элементов
    public int size() {
        return size;
    }
    // true если очередь пуста
    public boolean isEmpty() {
        return size == 0;
    }
    // Очищает очередь
    public void clear() {
        Arrays.fill(items, null);
        head = 0;
        size = 0;
    }
}