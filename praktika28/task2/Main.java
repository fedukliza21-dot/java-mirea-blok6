package praktika28.task2;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Александр");
        map.put("Петров", "Иван");
        map.put("Сидоров", "Александр");
        map.put("Смирнов", "Дмитрий");
        map.put("Кузнецов", "Иван");
        map.put("Попов", "Михаил");
        map.put("Волков", "Александр");
        map.put("Морозов", "Андрей");
        map.put("Новиков", "Сергей");
        map.put("Орлов", "Павел");
        return map;
    }

    public static int getSameFirstNameCount(Map<String, String> map, String name) {
        int count = 0;
        for (String value : map.values())
            if (name.equals(value)) count++;
        return count;
    }

    public static int getSameLastNameCount(Map<String, String> map, String lastName) {
        // Ключи HashMap уникальны: одна фамилия хранится не более одного раза.
        return map.containsKey(lastName) ? 1 : 0;
    }

    public static void main(String[] args) {
        Map<String, String> map = createMap();
        // Проверка без ввода и вывода, как требует методичка.
        if (map.size() != 10 || getSameFirstNameCount(map, "Александр") != 3 ||
            getSameFirstNameCount(map, "Иван") != 2 ||
            getSameFirstNameCount(map, "Олег") != 0 ||
            getSameLastNameCount(map, "Иванов") != 1 ||
            getSameLastNameCount(map, "Соколов") != 0)
            throw new AssertionError("Ошибка проверки словаря");
    }
}
