
/*
 * Question:
 * Write a Java program to check whether the given character
 * is uppercase or lowercase using character comparisons
 * and ASCII values, with logical operators only.
 */

public class CharacterCaseCheck {
    public static void main(String[] args) {
        char ch = 'H';

        boolean uppercase = (ch >= 'A') && (ch <= 'Z');
        boolean lowercase = (ch >= 'a') && (ch <= 'z');

        boolean uppercaseASCII = (ch >= 65) && (ch <= 90);
        boolean lowercaseASCII = (ch >= 97) && (ch <= 122);

        System.out.println("Uppercase using character: " + uppercase);
        System.out.println("Lowercase using character: " + lowercase);

        System.out.println("Uppercase using ASCII: " + uppercaseASCII);
        System.out.println("Lowercase using ASCII: " + lowercaseASCII);
    }
}
