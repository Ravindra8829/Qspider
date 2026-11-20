/*
Question:
Write a Java program to print the word "Java" five times using
Scanner class and one for loop.

Dry Run (assume the loop runs from i = 1 to i = 5):
i = 1 -> print Java
i = 2 -> print Java
i = 3 -> print Java
i = 4 -> print Java
i = 5 -> print Java
After i becomes 6, the condition i <= 5 is false and the loop stops.

Expected Output:
Java
Java
Java
Java
Java
*/

import java.util.Scanner;

public class PrintJavaFiveTimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask how many times the word should be printed.
        System.out.print("Enter the number of times to print Java: ");
        int endPoint = sc.nextInt();

        // Start the loop at 1 and continue up to the entered end point.
        for (int i = 1; i <= endPoint; i++) {
            // Print Java once in each iteration.
            System.out.println("Java");
        }
    }
}
