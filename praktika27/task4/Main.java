package praktika27.task4;

import java.util.TreeSet;
import java.util.NavigableSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // TreeSet хранит уникальные элементы в порядке возрастания.
        NavigableSet<Integer> queue = new TreeSet<>(
                List.of(40, 12, 8, 25, 60, 3, 17, 91, 54, 32));
        System.out.println("Очередь: " + queue);
        int[] expected = {3, 8, 12};
        for (int i = 0; i < expected.length; i++) {
            // Наименьшее число имеет наивысший приоритет.
            Integer value = queue.pollFirst();
            System.out.println("Извлечён элемент: " + value);
            if (value == null || value != expected[i]) throw new AssertionError();
        }
        System.out.println("Оставшиеся элементы: " + queue);
    }
}
