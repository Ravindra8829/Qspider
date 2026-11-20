/*
Question:
Write a Java program to print natural numbers in reverse order using
Scanner class, starting point, ending point, and one for loop.

Dry Run (startPoint = 10, endPoint = 1):
i = 10 -> print 10
i = 9  -> print 9
i = 8  -> print 8
...
i = 1  -> print 1
i becomes 0; 0 >= 1 is false, so the loop stops.

Expected Output:
10 9 8 7 6 5 4 3 2 1
*/

import java.util.Scanner;

public class PrintNaturalNumbersReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the number from which reverse printing should begin.
        System.out.print("Enter starting point: ");
        int startPoint = sc.nextInt();

        // Read the number at which reverse printing should stop.
        System.out.print("Enter ending point: ");
        int endPoint = sc.nextInt();

        // Decrease i by 1 after printing each number.
        for (int i = startPoint; i >= endPoint; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
