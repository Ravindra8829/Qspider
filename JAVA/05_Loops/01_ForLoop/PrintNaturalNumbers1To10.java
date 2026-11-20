/*
Question:
Write a Java program to print natural numbers from 1 to 10 using
Scanner class and one for loop. Take the starting point and ending
point from the user.

Dry Run (startPoint = 1, endPoint = 10):
i = 1 -> print 1
i = 2 -> print 2
i = 3 -> print 3
...
i = 10 -> print 10
i becomes 11; 11 <= 10 is false, so the loop stops.

Expected Output:
1 2 3 4 5 6 7 8 9 10
*/

import java.util.Scanner;

public class PrintNaturalNumbers1To10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the first number from the user.
        System.out.print("Enter starting point: ");
        int startPoint = sc.nextInt();

        // Read the last number from the user.
        System.out.print("Enter ending point: ");
        int endPoint = sc.nextInt();

        // Print every number from startPoint through endPoint.
        for (int i = startPoint; i <= endPoint; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
