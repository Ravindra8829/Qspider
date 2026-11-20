/*
Question:
Write a Java program to print even numbers from 100 to 200 using
a while loop and an if condition.

Dry Run:
i = 100 -> 100 % 2 == 0 -> print 100
i = 101 -> 101 % 2 != 0 -> do not print
i = 102 -> 102 % 2 == 0 -> print 102
The same check continues up to 200.
After i becomes 201, the while condition is false.

Expected Output (beginning and end):
100 102 104 106 ... 196 198 200
*/

public class EvenNumbers100To200 {
    public static void main(String[] args) {
        // Start checking from 100.
        int i = 100;

        // Continue until 200 is checked.
        while (i <= 200) {
            // Check whether the current number is divisible by 2.
            if (i % 2 == 0) {
                // Print the number if it is even.
                System.out.print(i + " ");
            }

            // Move to the next number.
            i++;
        }

        System.out.println();
    }
}
