package string;

// append(String str) - добавляет подстроку в конец
// toString() - делает изменяемою строку неизменяемой
// insert(int offset, String str) - Вставка в середину строки. Символы, находящиеся справа от указанного индекса, сдвигаются вправо.
// replace(int indexFromInclusive, int indexToExclusive, String replacement) - замена подстроки или элемента, первый индекс берётся включительно нежели второй
// deleteCharAt(int index) - удаление по индексу одного элемента/символа
// delete(int startIndexInclusive, int endIndexExclusive) - удаляет диапазон индексов, лева граница включительно правая нет
// reverse() - отзеркаливание текста
// setLength(int newLength) - позволяет оставить только заданное количество символов.


public class StringBuilderDemo {

    public String[] readPoem() {
        return new String[]{
                "   Это кто там ложку «ложит»?",
                "",
                "   ",
                "Знай, такого быть не может!",
                "  Ложку мы на стол кладём,  ",
                "",
                "А тебя – к обеду ждём."
        };
    }

    public String fixPoem(String[] poem) {
        // допишите код
        String str = new String();
        for (int i = 0; i < poem.length; i++) {
            str = poem[i];
            str.trim().replaceAll("\\s+", " ");
        }

        return str;
    }

    static void main() {

        StringBuilder textConstructor2 = new StringBuilder("Привет Строитель строк"); // Второй конструктор
        System.out.println(textConstructor2);

        StringBuilder textConstructor1 = new StringBuilder(); // Первый конструктор;
        textConstructor1.append("Привет");
        textConstructor1.append(" Строитель");
        textConstructor1.append(" Строк");
        System.out.println(textConstructor1);

        // append(String str)
        StringBuilder textConstructorIntCapacity = new StringBuilder(100); // так как StringBuilder похож по реализации на ArrayList<T>
        // он выделяет внутренний буфер определённой вместимости для элементов, так же этот буфер может расширяться при переполнении
        // Поэтому вместимость можно задать при помощи конструктора принимающего int
        textConstructorIntCapacity.append("Много вместимости можно писать романы.....");
        System.out.println(textConstructorIntCapacity);

        // toString()
        StringBuilder textMutable = new StringBuilder("Строку в тюрьму");
        String textToString = textMutable.toString(); // превратили мутабельное в немутабильное
        System.out.println(textToString);

        // insert(int index, String str)
        StringBuilder example = new StringBuilder("Кристина любит мандаринки");
        String exampleNew = example.insert(9, "Валерьевна ").toString();
        System.out.println(exampleNew);

        // replace (int firstIndex, int secondIndex, String str)
        StringBuilder replaceMethod = new StringBuilder("Кристина пользуется помадой");
        replaceMethod.replace(20, replaceMethod.length(), "ИИ");
        System.out.println(replaceMethod);

        // deleteCharAt(int index), delete(int indexStart, int indexEnd)
        StringBuilder deleteMetode = new StringBuilder("Кристина любитъ пить и шаурму");
        deleteMetode.deleteCharAt(14);
        deleteMetode.delete(19, deleteMetode.length());
        System.out.println(deleteMetode);

        StringBuilder deleteMetodeMode = new StringBuilder("SD-56-78-5433 (promo.by)");
        for(int i = deleteMetodeMode.length() - 1; i >=0 ; i--) {
            if(deleteMetodeMode.charAt(i) == '-'){
                deleteMetodeMode.deleteCharAt(i);
            }
        }

        int promoBy = deleteMetodeMode.indexOf(" (promo.by)");
        if (promoBy != -1){
            deleteMetodeMode.delete(promoBy, promoBy + " (promo.by)".length());
        }

        System.out.println(deleteMetodeMode);

        // reverse()
        StringBuilder reverseMethod = new StringBuilder("анитсирК");
        reverseMethod.reverse();
        System.out.println(reverseMethod);

        // setLength(int newLength)
        StringBuilder setLengthMethod = new StringBuilder("Провода нужно вставлять в заднюю часть системного блока");
        setLengthMethod.setLength(24);
        System.out.println(setLengthMethod);







    }


}
