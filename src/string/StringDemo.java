package string;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

import static java.lang.IO.print;
import static java.lang.IO.println;

// Locale (локаль) — это класс в Java, который хранит информацию о языке и регионе
// Locale.ROOT — это нейтральная, базовая локаль.

// boolean isEmpty() - проверяет объект на наличие строки в нём
// int length() - возвращает количество символов
// boolean isBlank() - проверяет на пустые пробелы
// String trim() - возвращает сроку из которой удалены пробельные символы в начале и в конце строки
//      replaceAll("\\s+"," ") - доработанный trim(), ищет совпадения по заданному правилу где \\s - это спецсимвол означающий пробел, табуляцию или перенос строки, а + это квантификатор означающий на что заменить

// ПОДСТРОКИ

// indexOf() - ищет подстроку слева на право
// lastIndexOf() - ищет справа на лево, вернёт -1 если не надёт ничего
//            (String str, int fromIndex) - сигнатура для обоих которая принимает индекс строки - откудого начать
// charAt(int index) - получить элемент по индексу
// boolean contains(String other) - возвращает true если подстрока будет обнаружена в любом месте строки, иначе false;
// boolean startsWith(String other) - вернёт true, если подстрока находиться в начале строки, иначе false
// boolean endsWith(String other) - вернёт true если подстрока находиться в конце строки, иначе false
// String substring(int beginIndex, int endIndex)
// String substring(int beginIndex) - возвращает искомую подстроку или символ
// String replace(String target, String replacement) - подменяет все вхождения подстроки target на строку replacement
// String replaceFirst(String target, String replacement) - заменяет лишь первое вхождение искомой подстроки
// split(String regex) - превращает строку в массив, а с помощью передаваемого в метод разделителя redex, элементы разделяются
// static join(String[] str, String regex) - из массива в строку
//             (String... strs) varargs - Аргумент произвольной длины


// ФОРМАТИРОВАНИЕ

// String.format(String format, Object... args) - статический метод в него передаётся два аргумента, 1- образец для форматирования с метками преобразования (какой тип данных подставить
//                                                                                                   2 - список значений

public class StringDemo {

    // поиск: Встречается ли в строке только одна подстрока
    static boolean onlySingleSubstring(String initialString, String str) {
        int number = initialString.indexOf(str);
        // в случае сравнения проблема в том что если 2 метода не найдут слово то получиться выражение -1 == -1
        // вывод "true", поэтому
        return number != -1 && number == initialString.lastIndexOf(str);
    }


    public void gradeBeautifier(String grades) {
        String[] student = grades.split(";"); // реализуйте метод здесь

        for(String str : student) {
            String[] student1 = str.split(",");
            StringBuilder stringBuilder = new StringBuilder(capitalize(student1[0]) + " " + capitalize(student1[1]) + " " + student1[2].toLowerCase() + " — ");
            System.out.println(stringBuilder.toString());
        }

    }

    // поиск в строке по началу
    public boolean startsWith(String initial, String other) {
        return initial.indexOf(other) == 0; // реализуйте метод
    }

    // поиск подстроки в конце слова
    public boolean endsWith(String initial, String other) {
        return initial.length() - other.length() == initial.lastIndexOf(other);
    }

    // мини реализация - Ctrl + F
    public int numberOfRepeats(String text, String substring) {
        if (text == null || text.isEmpty() || substring.isEmpty() || substring == null){
            return 0;
        }

        int count = 0;
        int index = text.indexOf(substring);

        while (index != -1) {
            count++;
            index = text.indexOf(substring, index + substring.length());
        }

        return count;
    }

    // Меняем у строки первый символ capsom
    public String capitalize(String str) {
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    static void main() {
        String a = "Привет";
        String b = "Привет";
        String c = new String("Привет");

        // Вывели адрес объекта байтов в массив + закодировали его
        println(a.getBytes(StandardCharsets.UTF_8));
        println(b.getBytes(StandardCharsets.UTF_16));

        // Вывели адрес объекта байтов в массив + применена кодировка ОС
        println(a.getBytes());
        println(b.getBytes());

        // Даст true так как ссылки равны
        println(a == b);

        // Вывели массив байт для строки
        println(Arrays.toString(a.getBytes()));
        println(Arrays.toString(b.getBytes()));

        // Тут уже сравниваем два разных объекта
        println(a == c); // будет false, другой объект другая ссылка
        println(a.equals(c)); // будет true, так как сравнивает посимвольно

        // Строки неизменяемые
        String world = "Мир";
        world.toUpperCase(); // тут мы создаём новую строку
        println(world); // Неутешительный
        String worldUp = world.toUpperCase(); // Капс
        String worldLow = world.toLowerCase(); // Не капс
        println(worldUp + "; " + worldLow); // Успех

        // isEmpty() + length()
        String password = "";
        if (password.isEmpty()) {
            println("Поле ввода пустое. Введите пароль");
        } else if(password.length() < 8){
            println("Пароль не может быть меньше 8 символов");
        } else {
            println("Успешный вход");
        }

        // isBlank() + trim() + replaceAll(a, a);
        String blank = "   ";
        String trim = " Привет как дела     " + "?";
        println(blank.isBlank());
        println(trim.trim());
        String normalized = trim.trim().replaceAll("\\s+", " ");
        println(normalized);

        // indexOf() lsatIndexOf() + (String str, int fromIndex)
        String indexOf = "Привет, мир дикого запада";
        long start = System.nanoTime();
        println(indexOf.indexOf("дикого")); // 12, так как подстрока начинается с 12 номера
        long end = System.nanoTime();
        println(((double)(end - start) /  1_000_000) + " мс");
        long start2 = System.nanoTime();
        println(indexOf.lastIndexOf("дикого"));; // 12, так как подстрока начинается с 12 номера
        long end2 = System.nanoTime();
        println((double)(end2 - start2) / 1_000_000 + " мс");

        println(indexOf.indexOf("мир", 9)); // вывод -1
        println(indexOf.lastIndexOf("мир", 9)); // вывод 8, метод находит букву "и" и сравнивает и искомым как первую букву слова, тем самым двигаясь слева на право, если не совпала, идёт дальше
        println(indexOf.lastIndexOf("мир", 7)); // а вот тут уже -1

        // использование метода onlySingleSubstring()
        if(onlySingleSubstring("Артур король-рыцарь, король или рыцарь?", "рыцарь")){
            println("1 раз");
        } else {
            println("Несколько раз");
        };


        // charAt(int index)
        // символ должен существовать иначе StringIndexOutOfBoundsException
        // символ за пределами границы
        String chatAt = "Котик прыгает на лапках";
        println(chatAt.charAt(1));
        println(chatAt.charAt(3));
        println(chatAt.charAt(4));
        println(chatAt.charAt(17));

        // contains(String other), startsWith(String other), endsWith(String other)
        println("Еду в автобусе, с наглыми людьми, что же мне делать".contains("же")); // true, подстрока есть
        println("Еду в автобусе, с наглыми людьми, что же мне делать".contains("бус")); // true, подстрока есть
        println("Еду в автобусе, с наглыми людьми, что же мне делать".contains("лгать")); // false, подстроки нету

        println("Еду в автобусе, с наглыми людьми, что же мне делать".startsWith("Еду")); // true, подстрока идёт с самого начала
        println("Еду в автобусе, с наглыми людьми, что же мне делать".startsWith("автобусе")); // false
        println("Еду в автобусе, с наглыми людьми, что же мне делать".startsWith("делать")); // false.

        println("Еду в автобусе, с наглыми людьми, что же мне делать".endsWith("делать")); // true, подстрока в конце строки
        println("Еду в автобусе, с наглыми людьми, что же мне делать".endsWith("что")); // false
        println("Еду в автобусе, с наглыми людьми, что же мне делать".endsWith("Едь")); // false

        //substring(int begin Index)
        println("Amaterasu".substring(4)); // вернёт erasu

        // replace(String target, String replacement), replaceFirst(String target, String replacement)
        String example = "Делай раз, делай два, делай раз";
        println(example.replace("раз", "глоток")); // output: Делай глоток, делай два, делай глоток
        println(example.replaceFirst("раз", "глоток")); // output: Делай глоток, делай два, делай раз

        // String[] split(String regex)
        // всё что находиться до первой запятой получит индекс [0], всё что между запятыми [1, 2, 3, и так далее]
        // ряд символов нельзя использовать как регулярное выражение, поэтому для того что бы передать в метод нужно написать перед символом два обратных слэша \\
        String excellent = "Мария Степанцова, Виталий Калакушкин, Николай Бездарев, Анастасия Крунцова";
        String excellentSlash = "Мария Степанцова 1.Виталий Калакушкин 2.Николай Бездарев 3.Анастасия Крунцова 4";

        String[] arraySrt = excellent.split(", ");

        for(String str : arraySrt){
            System.out.println(str + " - отлично");
        }

        String[] arraySrtSlash = excellentSlash.split("\\.");

        System.out.println(arraySrtSlash[0].equals("Мария Степанцова 1"));
        System.out.println(arraySrtSlash[1].equals("Виталий Калакушкин 2"));
        System.out.println(arraySrtSlash[2].equals("Николай Бездарев 3"));
        System.out.println(arraySrtSlash[3].equals("Анастасия Крунцова 4"));


        // static join(String[] str, String join), varargs
        String[] name = new String[]{
                "Кот батончик",
                "Хома Сапиенс",
                "Жираф Мелман"
        };

        String pets = String.join(", ", name);
        System.out.println(pets);

        String pets2 = String.join(", ", "Кот батончик", "Хома Сапиенс", "Жираф Мелман");
        System.out.println(pets2);


        //  String.format(String format, Object... args)
        // System.out.printf и String.format - Они всего лишь передают форматируемую строку и аргументы в специальный класс Formatter.
        String[] film = new String[]{"Обитель зла", "Остаться в живых", "Человек без души"}; // Вместо такой записи
        String strOut = "Первый фильм " + film[0] + " Второй фильм " + film[1] + " Третий фильм " + film[2]; // Пишем такую
        String strOutTrue = String.format("Первый фильм - %s, второй фильм - %s, третий фильм - %s", film[0], film[1], film[2]);
        System.out.println(strOut);
        System.out.println(strOutTrue);
        System.out.printf("Первый фильм - %s, второй фильм - %s, третий фильм - %s", film[0], film[1], film[2]);    // Либо сразу написать
        System.out.println();

        // %s - строки
        // %d - числа целые
        // %f - числа с точкой
        // %b - булевые значения
        // %c - для символов


        // расположение строки по левому или правому краю

        // Выравнивание по правому краю
        String pizza = "Пицца, 1 шт., 310.50";
        String tea = "Чай, 1 шт., 113.30";
        int[] numbers = {1,2,3,4,5,6,7,8,9,10};
        System.out.print(numbers[0]);
        System.out.printf("%25s", pizza); //  унификации длины строки
        System.out.println();
        System.out.print(numbers[1]);
        System.out.printf("%25s", tea);
        System.out.println();

        // Выравнивание по левому краю
        // отрицательное
        System.out.print(numbers[2]);
        System.out.printf("%-25s", pizza); //  унификации длины строки
        String discount = "-10%";
        System.out.println(discount);
        System.out.print(numbers[3]);
        System.out.printf("%-25s", tea);
        System.out.println(discount);


        // максимальное и минимальное количество символов для выводимой строки;

        // Целая часть — минимальное количество символов, дробная — максимальное.
        System.out.printf("%1.12s", pizza);
        System.out.println();
        double price = 12345.6789;
        System.out.printf("%2.2f", price); // можно задать количество символов после точки в дробях.




        // количество символов после плавающей точки в дробных числах


    }
}
