/*
Question:
Write a Java program for a gaming app that asks the user for their
age repeatedly until the entered age is 18 or above. Use Scanner
class and a do-while loop.

Dry Run (first age = 16, second age = 19):
First do-while iteration:
age = 16 -> age >= 18 is false -> ask for age again
Second iteration:
age = 19 -> age >= 18 is true -> stop repeating
Display that the user is eligible.

Expected Output (example):
Enter your age: 16
You must be 18 or older. Enter your age again.
Enter your age: 19
You are eligible to play the game.
*/

import java.util.Scanner;

public class GamingAppAgeEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declare a variable to store the user's age.
        int age;

        do {
            // Ask the user to enter their age.
            System.out.print("Enter your age: ");
            age = sc.nextInt();

            // Inform the user if they are below 18.
            if (age < 18) {
                System.out.println("You must be 18 or older. Enter your age again.");
            }
        } while (age < 18); // Repeat while the age is below 18.

        // This statement runs after the user enters an age of 18 or above.
        System.out.println("You are eligible to play the game.");
    }
}
