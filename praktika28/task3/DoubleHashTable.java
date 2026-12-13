package praktika28.task3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DoubleHashTable {
    private final List<List<Entry>> table = new ArrayList<>();
    private static final int SIZE = 11;

    private static class Entry {
        final double key;
        String value;
        Entry(double key, String value) { this.key = key; this.value = value; }
        @Override
        public String toString() { return key + " = " + value; }
    }

    public DoubleHashTable() {
        for (int i = 0; i < SIZE; i++) table.add(new ArrayList<>());
    }

    public int hash(double key) {
        // Double.hashCode учитывает двоичное представление вещественного ключа.
        return Math.floorMod(Double.hashCode(key), SIZE);
    }

    public void put(double key, String value) {
        Objects.requireNonNull(value);
        List<Entry> bucket = table.get(hash(key));
        for (Entry entry : bucket) {
            if (Double.compare(entry.key, key) == 0) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
    }

    public String get(double key) {
        for (Entry entry : table.get(hash(key)))
            if (Double.compare(entry.key, key) == 0) return entry.value;
        return null;
    }

    public boolean remove(double key) {
        return table.get(hash(key)).removeIf(entry -> Double.compare(entry.key, key) == 0);
    }

    public void printTable() {
        for (int i = 0; i < SIZE; i++)
            System.out.println(i + ": " + table.get(i));
    }
}
