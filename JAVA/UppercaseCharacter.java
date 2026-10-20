
/*
 * Question:
 * Write a Java program to check whether the given character
 * is an uppercase character or not.
 */

public class UppercaseCharacter {
    public static void main(String[] args) {
        char ch = 'H';

        boolean result = (ch >= 'A') && (ch <= 'Z');

        System.out.println(result);
    }
}
