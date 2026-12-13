package praktika27.task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class hashtab {
    private static final int SIZE = 11;
    private final List<List<Entry>> table = new ArrayList<>();

    private static class Entry {
        final String key;
        String value;
        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }
        @Override
        public String toString() { return key + " = " + value; }
    }

    public hashtab() { hashtabInit(); }

    // Преобразование ключа в индекс корзины.
    public int hashtabHash(String key) {
        return Math.floorMod(Objects.requireNonNull(key).hashCode(), SIZE);
    }

    // Инициализация пустой таблицы.
    public void hashtabInit() {
        table.clear();
        for (int i = 0; i < SIZE; i++) table.add(new ArrayList<>());
    }

    // Добавление пары или обновление существующего значения.
    public void hashtabAdd(String key, String value) {
        Objects.requireNonNull(value);
        List<Entry> bucket = table.get(hashtabHash(key));
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
    }

    // Поиск по ключу внутри корзины.
    public String hashtabLookup(String key) {
        for (Entry entry : table.get(hashtabHash(key))) {
            if (entry.key.equals(key)) return entry.value;
        }
        return null;
    }

    // Удаление пары по ключу.
    public boolean hashtabDelete(String key) {
        return table.get(hashtabHash(key)).removeIf(entry -> entry.key.equals(key));
    }

    public void printTable() {
        for (int i = 0; i < SIZE; i++)
            System.out.println(i + ": " + table.get(i));
    }
}
