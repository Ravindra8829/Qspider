/*
Question:
Write a Java program to print a centered star pattern with 3 rows:
one star in the first row, three stars in the second row, and five
stars in the third row.

Dry Run:
num = 3
Row 1: print 2 spaces, then 1 star.
Row 2: print 1 space, then 3 stars.
Row 3: print 0 spaces, then 5 stars.
The outer loop controls rows. The first inner loop prints leading
spaces and the second inner loop prints stars.

Expected Pattern:
  *
 ***
*****
*/

public class CenteredStarPyramidThreeRows {
    public static void main(String[] args) {
        // Number of rows in the pyramid.
        int num = 3;

        // Outer loop controls the rows.
        for (int i = 1; i <= num; i++) {
            // Print leading spaces to move the stars toward the center.
            for (int j = 1; j <= num - i; j++) {
                System.out.print(" ");
            }

            // Print an odd number of stars in each row.
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }

            // Move to the next row.
            System.out.println();
        }
    }
}
