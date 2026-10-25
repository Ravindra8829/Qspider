
/*
 * Question: Write a Java program to check whether the given input
 * is an alphabet, digit, or special character using the
 * conditional (ternary) operator.
 */

public class AlphabetDigitOrSpecialCharacter {
    public static void main(String[] args) {

        // Initialize a character variable.
        char ch = 'A';

        // Check whether the character is an alphabet, digit, or special character.
        String res = ((ch >= 'A' && ch <= 'Z') ||
                      (ch >= 'a' && ch <= 'z'))
                      ? "Alphabet"
                      : (ch >= '0' && ch <= '9')
                      ? "Digit"
                      : "Special Character";

        // Print the final result.
        System.out.println(res);
    }
}

/*
 * Logic Explanation:
 *
 * 1. First, we initialize the character variable ch with 'A'.
 *
 * 2. The first condition checks whether ch is an uppercase
 *    alphabet (A-Z) OR a lowercase alphabet (a-z).
 *
 *    The && operator checks whether both parts of a range
 *    are true, while the || operator means either alphabet
 *    condition can be true.
 *
 * 3. If the first condition is true, the ternary operator
 *    returns "Alphabet".
 *
 * 4. If the first condition is false, Java checks the second
 *    condition: whether ch is between '0' and '9'.
 *    If true, it returns "Digit".
 *
 * 5. If both conditions are false, the final alternative
 *    returns "Special Character".
 *
 * 6. The conditional operator uses this structure:
 *    condition ? valueIfTrue : valueIfFalse
 *
 *    Here, nested ternary operators allow us to check
 *    multiple conditions without using if-else statements.
 *
 * 7. Finally, System.out.println(res) displays the result.
 *
 * Output for ch = 'A':
 * Alphabet
 */
