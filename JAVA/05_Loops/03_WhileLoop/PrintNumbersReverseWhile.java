/*
Question:
Write a Java program to print numbers in reverse order using a
while loop. The user enters the starting and ending values.

Dry Run (startPoint = 10, endPoint = 1):
i = 10 -> print 10, then i becomes 9
i = 9  -> print 9, then i becomes 8
...
i = 1  -> print 1, then i becomes 0
i = 0 -> 0 >= 1 is false -> stop

Expected Output:
10 9 8 7 6 5 4 3 2 1
*/

import java.util.Scanner;

public class PrintNumbersReverseWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the starting number.
        System.out.print("Enter starting point: ");
        int startPoint = sc.nextInt();

        // Read the ending number.
        System.out.print("Enter ending point: ");
        int endPoint = sc.nextInt();

        // Initialize i with the starting number.
        int i = startPoint;

        // Continue while i has not gone below the ending number.
        while (i >= endPoint) {
            // Print the current number.
            System.out.print(i + " ");

            // Decrease i by 1.
            i--;
        }

        System.out.println();
    }
}
