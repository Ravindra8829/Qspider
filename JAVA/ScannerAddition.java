
/*
 * Question: Write a Java program to perform addition of two
 * numbers by taking input from the user using the Scanner class.
 */

import java.util.Scanner;

public class ScannerAddition {
    public static void main(String[] args) {

        // Create an object of the Scanner class.
        Scanner sc = new Scanner(System.in);

        // Take the first number from the user.
        System.out.println("Enter first number:");
        int a = sc.nextInt();

        // Take the second number from the user.
        System.out.println("Enter second number:");
        int b = sc.nextInt();

        // Perform addition of both numbers.
        int sum = a + b;

        // Display the addition result.
        System.out.println("Addition of two numbers: " + sum);

        // Close the Scanner object.
        sc.close();
    }
}

/*
 * Logic Explanation:
 *
 * 1. import java.util.Scanner;
 *    This statement imports the Scanner class from the
 *    java.util package so that we can take user input.
 *
 * 2. Scanner sc = new Scanner(System.in);
 *    We create an object named sc of the Scanner class.
 *    System.in allows the program to receive keyboard input.
 *
 * 3. int a = sc.nextInt();
 *    The nextInt() method accepts an integer from the user
 *    and stores it in variable a.
 *
 * 4. int b = sc.nextInt();
 *    The nextInt() method accepts another integer and
 *    stores it in variable b.
 *
 * 5. int sum = a + b;
 *    Both numbers are added, and the result is stored
 *    in the sum variable.
 *
 * 6. System.out.println();
 *    Displays the addition result on the console.
 *
 * 7. sc.close();
 *    Closes the Scanner object after taking user input.
 *
 * Important Scanner Steps:
 *
 *    1. Import Statement
 *    2. Object Creation
 *    3. Calling a Non-Static Method
 *
 * Output Example:
 * Enter first number:
 * 10
 * Enter second number:
 * 20
 * Addition of two numbers: 30
 */
