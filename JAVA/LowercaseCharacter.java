
/*
 * Question:
 * Write a Java program to check whether the given character
 * is a lowercase character or not.
 */

public class LowercaseCharacter {
    public static void main(String[] args) {
        char ch = 'h';

        boolean result = (ch >= 'a') && (ch <= 'z');

        System.out.println(result);
    }
}
