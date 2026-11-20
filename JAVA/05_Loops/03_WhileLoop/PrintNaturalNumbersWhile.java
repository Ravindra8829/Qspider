/*
Question:
Write a Java program to print natural numbers using a while loop.
The described loop starts at i = 1 and continues while i < 10.

Dry Run:
i = 1 -> condition 1 < 10 is true -> print 1, then i becomes 2
i = 2 -> print 2, then i becomes 3
...
i = 9 -> print 9, then i becomes 10
i = 10 -> condition 10 < 10 is false -> stop

Expected Output:
1 2 3 4 5 6 7 8 9
*/

public class PrintNaturalNumbersWhile {
    public static void main(String[] args) {
        // Initialize i with the first natural number.
        int i = 1;

        // Continue while i is less than 10.
        while (i < 10) {
            // Print the current value of i.
            System.out.print(i + " ");

            // Increase i by 1 to move to the next number.
            i++;
        }

        // Move to the next line after printing the numbers.
        System.out.println();
    }
}
