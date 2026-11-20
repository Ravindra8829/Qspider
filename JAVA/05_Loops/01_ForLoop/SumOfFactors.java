/*
Question:
Write a Java program to find the sum of all factors of a given number
using Scanner class, one for loop, and one if condition.

Dry Run (input = 6, sum = 0 initially):
i = 1 -> 6 % 1 == 0 -> sum = 0 + 1 = 1
i = 2 -> 6 % 2 == 0 -> sum = 1 + 2 = 3
i = 3 -> 6 % 3 == 0 -> sum = 3 + 3 = 6
i = 4 -> 6 % 4 != 0 -> sum remains 6
i = 5 -> 6 % 5 != 0 -> sum remains 6
i = 6 -> 6 % 6 == 0 -> sum = 6 + 6 = 12

Expected Output:
Sum of factors = 12
*/

import java.util.Scanner;

public class SumOfFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the number whose factors must be added.
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Start the total at zero because no factors have been added yet.
        int sum = 0;

        // Check every possible factor from 1 through num.
        for (int i = 1; i <= num; i++) {
            // A number is a factor when the remainder is zero.
            if (num % i == 0) {
                // Add the factor to the running total.
                sum = sum + i;
            }
        }

        // Display the sum of all factors.
        System.out.println("Sum of factors = " + sum);
    }
}
