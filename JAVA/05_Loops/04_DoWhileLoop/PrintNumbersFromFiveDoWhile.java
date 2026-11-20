/*
Question:
The description provided was: print numbers from 1 to 5 using a
do-while loop, with i initialized to 5 and i++ inside the do block.
Those details conflict with printing 1 to 5 in ascending order.
This version follows the stated initial value and increment: it
prints 5 once, then stops because the condition i <= 5 is false.

Dry Run:
i = 5 -> do block runs first -> print 5
i++ makes i = 6
Check while condition: 6 <= 5 is false
Loop stops.

Expected Output:
5

To print 1 to 5 in ascending order, initialize i = 1 and use
i++ with the condition i <= 5.
*/

public class PrintNumbersFromFiveDoWhile {
    public static void main(String[] args) {
        // Initialize i with 5 as described.
        int i = 5;

        do {
            // The do block executes at least once.
            System.out.println(i);

            // Increase i by 1.
            i++;
        } while (i <= 5); // Check the condition after executing the do block.
    }
}
