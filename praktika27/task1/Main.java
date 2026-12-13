package praktika27.task1;

public class Main {
    public static void main(String[] args) {
        hashtab table = new hashtab();
        // Строки Aa и BB имеют одинаковый hashCode, но разные ключи.
        table.hashtabAdd("Aa", "Первый");
        table.hashtabAdd("BB", "Второй");
        table.hashtabAdd("Aa", "Обновлённый");
        if (!"Обновлённый".equals(table.hashtabLookup("Aa")) ||
            !"Второй".equals(table.hashtabLookup("BB")))
            throw new AssertionError("Ошибка обработки коллизии");
        table.printTable();
        if (!table.hashtabDelete("Aa") || table.hashtabLookup("Aa") != null ||
            !"Второй".equals(table.hashtabLookup("BB")))
            throw new AssertionError("Ошибка удаления");
        table.hashtabInit();
        if (table.hashtabLookup("BB") != null) throw new AssertionError("Ошибка очистки");
        System.out.println("Все проверки пройдены");
    }
}
