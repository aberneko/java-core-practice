package string;

import java.util.Scanner;

public class CheckPrinter {

    private static int findMaxLength(String[] elements) {
        int max = 0;
        for (String e : elements) {
            if (e.length() > max) {
                max = e.length();
            }
        }
        return max;
    }

    public static void printCheck(String[] items) {
        String[] names = new String[items.length];
        String[] counts = new String[items.length];

        // Раскладываем названия и количества по своим массивам
        for (int i = 0; i < items.length; i++) {
            String[] parts = items[i].split(",");
            names[i] = parts[0].trim();
            counts[i] = parts[1].trim();
        }

        // Ищем максимум отдельно для 1-го и 2-го столбца
        int maxNameLen = findMaxLength(names);   // 7 ("Печенье")
        int maxCountLen = findMaxLength(counts); // 5 ("1 шт.")

        // +1 к ширине + 1 пробел в шаблоне = ровно 2 пробела после самого длинного слова в каждом столбце
        String format = "%-" + (maxNameLen + 1) + "s %-" + (maxCountLen + 1) + "s %s%n";

        for (String item : items) {
            String[] parts = item.split(",");
            System.out.printf(format, parts[0].trim(), parts[1].trim(), parts[2].trim());
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите количество записей:");
        int n = Integer.parseInt(scanner.nextLine());
        String[] values = new String[n];
        for (int i=0; i<n; ++i)
            values[i] = scanner.nextLine();
        printCheck(values);
    }
}