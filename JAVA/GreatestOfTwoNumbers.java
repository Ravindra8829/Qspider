
/*
 * Question: Write a Java program to find the greatest of
 * two numbers using the if-else statement.
 */

import java.util.Scanner;

public class GreatestOfTwoNumbers {
    public static void main(String[] args) {

        // Create an object of the Scanner class.
        Scanner sc = new Scanner(System.in);

        // Accept the first number.
        System.out.println("Enter first number:");
        int a = sc.nextInt();

        // Accept the second number.
        System.out.println("Enter second number:");
        int b = sc.nextInt();

        // Compare both numbers.
        if (a > b) {
            System.out.println("Greatest number is: " + a);
        } else {
            System.out.println("Greatest number is: " + b);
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
 * 3. Accept two integer values and store them in a and b.
 *
 * 4. if (a > b)
 *    Checks whether a is greater than b.
 *
 * 5. If the condition is true:
 *    The if block executes and prints a as the greatest number.
 *
 * 6. If the condition is false:
 *    The else block executes and prints b.
 *
 * 7. Close the Scanner object.
 *
 * Output Example:
 * Enter first number:
 * 40
 * Enter second number:
 * 20
 * Greatest number is: 40
 */
