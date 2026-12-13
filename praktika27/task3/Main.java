package praktika27.task3;

import praktika27.task1.hashtab;

public class Main {
    public static void main(String[] args) {
        hashtab table = praktika27.task2.Main.createDictionary();
        System.out.println("Поиск pear: " + table.hashtabLookup("pear"));
        System.out.println("Удаление pear: " + table.hashtabDelete("pear"));
        System.out.println("Повторный поиск pear: " + table.hashtabLookup("pear"));
        System.out.println("Удаление отсутствующего ключа: " + table.hashtabDelete("pear"));
        if (table.hashtabLookup("pear") != null) throw new AssertionError();
        table.printTable();
    }
}
