/*
Question:
Write a Java program to print a 5 x 5 star matrix using nested for
loops. Use row = 5 and column = 5.

Dry Run:
Outer loop i = 1: inner loop prints 5 stars.
Outer loop i = 2: inner loop prints 5 stars.
Outer loop i = 3: inner loop prints 5 stars.
Outer loop i = 4: inner loop prints 5 stars.
Outer loop i = 5: inner loop prints 5 stars.
The inner loop completes all 5 columns before the outer loop moves
to the next row.

Expected Pattern:
* * * * *
* * * * *
* * * * *
* * * * *
* * * * *
*/

public class StarMatrix5By5 {
    public static void main(String[] args) {
        // Number of rows in the matrix.
        int row = 5;

        // Number of columns in the matrix.
        int column = 5;

        // Outer loop controls the rows.
        for (int i = 1; i <= row; i++) {
            // Inner loop controls the columns in the current row.
            for (int j = 1; j <= column; j++) {
                // Print one star followed by a space.
                System.out.print("* ");
            }

            // Move to the next line after one row is complete.
            System.out.println();
        }
    }
}
