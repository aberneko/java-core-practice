package string;

import java.util.Locale;
import java.util.Scanner;

public class PoemFixer {

    int numberOfRepeats(String text, String substring) {
        StringBuilder textStr = new StringBuilder(text);
        int count = 0;
        while (!(textStr.indexOf(substring) == -1)) {
            count++;
            textStr.delete(0, textStr.indexOf(substring) + substring.length());
        }
        return count;
    }

    public boolean isPalindromeWord(String str) {
        StringBuilder line = new StringBuilder(str);
        return line.reverse().toString().equals(str);
    }

    public boolean isPalindromeLine(String str) {
        String clearSpace = str.substring(0, 1).toLowerCase() + str.substring(1).replaceAll("\\s+", "");
        String strB = new StringBuilder(clearSpace).reverse().toString();
        return clearSpace.equals(strB);
    }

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
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < poem.length; i++) {
            String line = poem[i].trim().replaceAll("\\s+", " ");
            if (!line.isEmpty()){
                if(str.length() > 0) {
                    str.append('\n');
                }
            }
            str.append(line);
        }

        return str.toString();
    }

    public static void main(String[] args) {
        PoemFixer poemFixer = new PoemFixer();
        String[] poem = poemFixer.readPoem();
        String poemAsString = poemFixer.fixPoem(poem);
        System.out.println(poemAsString);


        int count = poemFixer.numberOfRepeats("String test test test test", "test");
        System.out.println(count);

        Scanner scanner = new Scanner(System.in);
        String palindrome = scanner.next();
        scanner.nextLine();
        System.out.println(poemFixer.isPalindromeWord(palindrome));

        String palindromeLine = "Молебен о коне беломв";
        System.out.println(poemFixer.isPalindromeLine(palindromeLine));
    }

}
