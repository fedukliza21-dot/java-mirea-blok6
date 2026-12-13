package praktika28.task1;

import java.util.HashSet;
import java.util.TreeSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>(List.of("pear", "apple", "banana", "kiwi", "apple"));
        System.out.println("HashSet: " + hashSet);
        // Конструктор TreeSet принимает исходную коллекцию.
        TreeSet<String> treeSet = new TreeSet<>(hashSet);
        System.out.println("TreeSet: " + treeSet);
        if (!List.copyOf(treeSet).equals(List.of("apple", "banana", "kiwi", "pear")))
            throw new AssertionError();
    }
}
