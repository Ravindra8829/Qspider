/*
 * Question: Write a Java program to check whether the given
 * number is even or odd using the Scanner class and if statement.
 */

package Qspider.JAVA;

import java.util.Scanner;

public class EvenOrOddUsingIf {
    public static void main(String[] args) {

        // Create an object of the Scanner class.
        Scanner sc = new Scanner(System.in);

        // Take an integer input from the user.
        System.out.println("Enter a number:");
        int num = sc.nextInt();

        // Check whether the number is odd.
        if (num % 2 != 0) {
            System.out.println("Number is Odd");
        }

        // Check whether the number is even.
        if (num % 2 == 0) {
            System.out.println("Number is Even");
        }

        // Close the Scanner object.
        sc.close();
    }
}

/*
 * Logic Explanation:
 *
 * 1. import java.util.Scanner;
 *    Imports the Scanner class to accept user input.
 *
 * 2. Scanner sc = new Scanner(System.in);
 *    Creates an object of the Scanner class.
 *
 * 3. int num = sc.nextInt();
 *    Accepts an integer from the user and stores it in num.
 *
 * 4. if (num % 2 != 0)
 *    The modulus operator (%) returns the remainder.
 *    If the remainder is not equal to zero, the number is odd.
 *    Therefore, the program prints "Number is Odd".
 *
 * 5. if (num % 2 == 0)
 *    If the remainder is equal to zero, the number is even.
 *    Therefore, the program prints "Number is Even".
 *
 * 6. sc.close();
 *    Closes the Scanner object.
 *
 * Important:
 *    We have used two separate if statements instead of
 *    an if-else statement.
 *
 *    For an even number, only the second if condition is true.
 *    For an odd number, only the first if condition is true.
 *
 * Output Example 1:
 * Enter a number:
 * 10
 * Number is Even
 *
 * Output Example 2:
 * Enter a number:
 * 7
 * Number is Odd
 */
