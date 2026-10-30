
/*
 * Question: Write a Java program to check whether the given
 * input character is a vowel or consonant using Scanner
 * and the if-else statement.
 */

import java.util.Scanner;

public class VowelOrConsonant {
    public static void main(String[] args) {

        // Create an object of the Scanner class.
        Scanner sc = new Scanner(System.in);

        // Accept a character from the user.
        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        // Check whether the character is a vowel.
        if (ch == 'a' || ch == 'e' || ch == 'i' ||
            ch == 'o' || ch == 'u' ||
            ch == 'A' || ch == 'E' || ch == 'I' ||
            ch == 'O' || ch == 'U') {

            System.out.println("Given character is a Vowel.");

        } else {
            System.out.println("Given character is a Consonant.");
        }

        // Close the Scanner object.
        sc.close();
    }
}

/*
 * Logic Explanation:
 *
 * 1. Import the Scanner class to accept user input.
 *
 * 2. Create a Scanner object using System.in.
 *
 * 3. char ch = sc.next().charAt(0);
 *    next() accepts a word from the user.
 *    charAt(0) extracts the first character from that word.
 *
 * 4. The if condition checks whether the entered character
 *    is one of the five vowels: a, e, i, o, u.
 *    It also checks their uppercase versions.
 *
 * 5. The || operator means OR.
 *    If any one of the vowel conditions is true,
 *    the if block executes and prints Vowel.
 *
 * 6. If none of the vowel conditions is true,
 *    the else block executes and prints Consonant.
 *
 * 7. Close the Scanner object.
 *
 * Output Example 1:
 * Enter a character:
 * A
 * Given character is a Vowel.
 *
 * Output Example 2:
 * Enter a character:
 * B
 * Given character is a Consonant.
 */
