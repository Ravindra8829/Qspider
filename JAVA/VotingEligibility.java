
/*
 * Question: Write a Java program to check whether a candidate
 * is eligible for voting or not using the if-else statement.
 */

import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {

        // Create an object of the Scanner class.
        Scanner sc = new Scanner(System.in);

        // Take the candidate's age as input.
        System.out.println("Enter your age:");
        int age = sc.nextInt();

        // Check voting eligibility.
        if (age >= 18) {
            System.out.println("Candidate is eligible for voting.");
        } else {
            System.out.println("Candidate is not eligible for voting.");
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
 * 3. Accept the candidate's age using nextInt()
 *    and store it in the age variable.
 *
 * 4. if (age >= 18)
 *    Checks whether the candidate's age is 18 or above.
 *
 * 5. If the condition is true:
 *    The if block executes and prints that the candidate
 *    is eligible for voting.
 *
 * 6. If the condition is false:
 *    The else block executes and prints that the candidate
 *    is not eligible for voting.
 *
 * 7. Close the Scanner object.
 *
 * Output Example 1:
 * Enter your age:
 * 22
 * Candidate is eligible for voting.
 *
 * Output Example 2:
 * Enter your age:
 * 16
 * Candidate is not eligible for voting.
 */
