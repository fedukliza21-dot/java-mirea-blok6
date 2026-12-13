package praktika27.task2;

import praktika27.task1.hashtab;

public class Main {
    public static hashtab createDictionary() {
        hashtab table = new hashtab();
        String[] keys = {"apple", "pear", "plum", "banana", "orange",
                         "lemon", "peach", "cherry", "grape", "kiwi"};
        for (int i = 0; i < keys.length; i++)
            table.hashtabAdd(keys[i], String.valueOf(i + 1));
        for (int i = 0; i < keys.length; i++)
            if (!String.valueOf(i + 1).equals(table.hashtabLookup(keys[i])))
                throw new AssertionError("Ошибка поиска " + keys[i]);
        return table;
    }
    public static void main(String[] args) {
        hashtab table = createDictionary();
        System.out.println("Словарь из 10 элементов:");
        table.printTable();
    }
}
