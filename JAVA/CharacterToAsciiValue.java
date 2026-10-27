
/*
 * Question: Write a Java program to convert a character into
 * its corresponding ASCII value using primitive widening typecasting.
 */

public class CharacterToAsciiValue {
    public static void main(String[] args) {

        // Initialize a character variable.
        char ch = 'A';

        // Automatically convert the character into an integer value.
        int num = ch;

        // Print the integer value.
        System.out.println(num);
    }
}

/*
 * Logic Explanation:
 *
 * 1. char ch = 'A';
 *    The variable ch stores the character 'A'.
 *
 * 2. int num = ch;
 *    Java automatically converts the character into its
 *    corresponding numeric Unicode value.
 *
 *    For the character 'A', the value is 65.
 *    ASCII also assigns the value 65 to uppercase 'A'.
 *
 * 3. System.out.println(num);
 *    This prints the numeric value stored in num.
 *
 * Important:
 *    char is a 2-byte primitive data type in Java, while int
 *    is a 4-byte primitive data type. Converting char to int
 *    is a widening primitive conversion.
 *
 *    Java uses Unicode, which includes ASCII values for the
 *    basic English characters.
 *
 * Output:
 * 65
 */
