/*
Question:
Write a Java program to print a decreasing left-aligned star pattern
of 5 rows using two for loops, one if condition, and one else block.

Dry Run (num = 5):
i = 1: j = 1 to 5 -> i + j <= 6, print 5 stars
i = 2: j = 1 to 4 -> print 4 stars; last position is a space
i = 3: j = 1 to 3 -> print 3 stars; remaining positions are spaces
i = 4: j = 1 to 2 -> print 2 stars; remaining positions are spaces
i = 5: j = 1 -> print 1 star; remaining positions are spaces

Expected Pattern:
*****
****
***
**
*
*/

public class DecreasingStarTriangle {
    public static void main(String[] args) {
        // Total number of rows and columns.
        int num = 5;

        // Outer loop controls the rows.
        for (int i = 1; i <= num; i++) {
            // Inner loop checks each column position.
            for (int j = 1; j <= num; j++) {
                // Print stars while the column is within the decreasing row width.
                if (i + j <= num + 1) {
                    System.out.print("*");
                } else {
                    // Print spaces after the stars in the current row.
                    System.out.print(" ");
                }
            }

            // Move to the next row.
            System.out.println();
        }
    }
}
