/*
Question:
Write a Java program to print an increasing left-aligned star pattern
of 5 rows using two for loops, one if condition, and one else block.

Dry Run (num = 5):
i = 1: j = 1 -> 1 >= 1, print *
       j = 2 to 5 -> condition false, print spaces
i = 2: j = 1, 2 -> print **; remaining positions are spaces
i = 3: j = 1, 2, 3 -> print ***; remaining positions are spaces
i = 4: j = 1, 2, 3, 4 -> print ****; remaining position is a space
i = 5: j = 1 to 5 -> print *****

Expected Pattern:
*
**
***
****
*****
*/

public class IncreasingStarTriangle {
    public static void main(String[] args) {
        // Total number of rows and columns.
        int num = 5;

        // Outer loop controls the rows.
        for (int i = 1; i <= num; i++) {
            // Inner loop checks each column position.
            for (int j = 1; j <= num; j++) {
                // Print a star when the column number is not greater than the row number.
                if (i >= j) {
                    System.out.print("*");
                } else {
                    // Print a space in the remaining positions.
                    System.out.print(" ");
                }
            }

            // Move to the next row.
            System.out.println();
        }
    }
}
