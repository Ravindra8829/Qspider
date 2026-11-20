/*
Question:
Write a Java program to count the digits in a number entered by the
user using Scanner class and a do-while loop.

Dry Run (input = 4521):
num = 4521, count = 0
4521 / 10 = 452, count = 1
452 / 10 = 45, count = 2
45 / 10 = 4, count = 3
4 / 10 = 0, count = 4
Now num is 0, so the loop stops.

Expected Output:
Number of digits = 4
*/

import java.util.Scanner;

public class CountDigitsDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the number from the user.
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Start the digit count at zero.
        int count = 0;

        // Use the absolute value so a negative sign is not counted as a digit.
        if (num < 0) {
            num = -num;
        }

        do {
            // Remove the last digit by dividing the number by 10.
            num = num / 10;

            // Count the digit that was removed.
            count++;
        } while (num != 0); // Repeat until no digits remain.

        // Display the total number of digits.
        System.out.println("Number of digits = " + count);
    }
}
