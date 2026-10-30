
/*
 * Question: Write a Java program to accept and display
 * personal details of a user using the Scanner class.
 */

import java.util.Scanner;

public class ScannerPersonalDetails {
    public static void main(String[] args) {

        // Create an object of the Scanner class.
        Scanner sc = new Scanner(System.in);

        // Accept the user's name.
        System.out.println("Enter your name:");
        String name = sc.nextLine();

        // Accept the user's age.
        System.out.println("Enter your age:");
        int age = sc.nextInt();

        // Clear the leftover newline after nextInt().
        sc.nextLine();

        // Accept the user's city.
        System.out.println("Enter your city:");
        String city = sc.nextLine();

        // Accept the user's mobile number.
        System.out.println("Enter your mobile number:");
        long mobileNumber = sc.nextLong();

        // Display the personal details.
        System.out.println("\n----- Personal Details -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
        System.out.println("Mobile Number: " + mobileNumber);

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
 *    Creates an object named sc to read keyboard input.
 *
 * 3. String name = sc.nextLine();
 *    Accepts the user's complete name, including spaces.
 *
 * 4. int age = sc.nextInt();
 *    Accepts the user's age as an integer.
 *
 * 5. sc.nextLine();
 *    Consumes the leftover newline after nextInt().
 *    This allows the nextLine() method to accept city correctly.
 *
 * 6. String city = sc.nextLine();
 *    Accepts the user's city, including spaces.
 *
 * 7. long mobileNumber = sc.nextLong();
 *    Accepts the mobile number as a long integer.
 *
 * 8. System.out.println();
 *    Displays all the personal details entered by the user.
 *
 * 9. sc.close();
 *    Closes the Scanner object.
 *
 * Output Example:
 * Enter your name:
 * Ravi Kumar
 * Enter your age:
 * 25
 * Enter your city:
 * Pune
 * Enter your mobile number:
 * 9876543210
 *
 * ----- Personal Details -----
 * Name: Ravi Kumar
 * Age: 25
 * City: Pune
 * Mobile Number: 9876543210
 */
