import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExercise {
    public static void main(String[] args) {
        // 1. Создание нового ArrayList, добавление цветов и вывод коллекции
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Orange");
        colors.add("White");
        colors.add("Black");
        System.out.println("1. Список: " + colors);

        // 2. Итерация по всем элементам списка
        System.out.println("2. Перебор элементов:");
        for (String color : colors) {
            System.out.println("   - " + color);
        }

        // 3. Вставка элемента на первую позицию
        colors.add(0, "Pink");
        System.out.println("3. После вставки на 1-ю позицию: " + colors);

        // 4. Получение элемента по заданному индексу
        String element = colors.get(2);
        System.out.println("4. Элемент с индексом 2: " + element);

        // 5. Обновление конкретного элемента заданным значением
        colors.set(2, "Yellow");
        System.out.println("5. После замены элемента с индексом 2: " + colors);

        // 6. Удаление третьего элемента из списка (третий по счёту — это индекс 2)
        colors.remove(2);
        System.out.println("6. После удаления 3-го элемента: " + colors);

        // 7. Поиск элемента в списке
        boolean hasRed = colors.contains("Red");
        int redIndex = colors.indexOf("Red");
        System.out.println("7. Содержит 'Red': " + hasRed + " (индекс: " + redIndex + ")");

        // 8. Сортировка списка
        Collections.sort(colors);
        System.out.println("8. После сортировки: " + colors);

        // 9. Копирование одного списка в другой
        @SuppressWarnings("unchecked")
        ArrayList<String> clonedColors = (ArrayList<String>) colors.clone();
        System.out.println("9. Скопированный список: " + clonedColors);

        // 10. Реверсирование элементов
        Collections.reverse(colors);
        System.out.println("10. После реверса: " + colors);

        // 11. Сравнение двух списков (equals)
        boolean areEqual = colors.equals(clonedColors);
        System.out.println("11. Списки colors и clonedColors равны: " + areEqual);

        // 12. Очистка списка
        clonedColors.clear();
        System.out.println("12. После очистки clonedColors: " + clonedColors);

        // 13. Проверка, пуст ли список (isEmpty)
        System.out.println("13. Список copiedColors пуст: " + clonedColors.isEmpty());
        System.out.println("    Список colors пуст: " + colors.isEmpty());

        // 14. Увеличение ёмкости (внутреннего буфера) списка
        colors.ensureCapacity(20);
        System.out.println("14. Емкость увеличена до 20 (размер size остался: " + colors.size() + ")");

        // 15. Обрезка ёмкости списка до текущего размера (trimToSize)
        colors.trimToSize();
        System.out.println("15. Емкость обрезана до текущего размера (" + colors.size() + ")");
    }
}
