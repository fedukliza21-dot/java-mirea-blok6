package praktika28.task3;

public class Main {
    public static void main(String[] args) {
        DoubleHashTable table = new DoubleHashTable();
        double[] keys = {1.25, 2.5, 3.75, -4.5, 0.125, 6.2, 7.7, 8.8, 9.9, 10.01};
        for (int i = 0; i < keys.length; i++) table.put(keys[i], "Значение " + (i + 1));
        table.printTable();
        for (int i = 0; i < keys.length; i++)
            if (!("Значение " + (i + 1)).equals(table.get(keys[i]))) throw new AssertionError();
        System.out.println("Поиск 3.75: " + table.get(3.75));
        table.put(3.75, "Новое значение");
        if (!"Новое значение".equals(table.get(3.75))) throw new AssertionError();
        System.out.println("Удаление 3.75: " + table.remove(3.75));
        System.out.println("После удаления: " + table.get(3.75));
        if (table.get(3.75) != null || table.remove(3.75)) throw new AssertionError();
    }
}
