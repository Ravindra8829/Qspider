/*
Question:
Write a Java program to print uppercase alphabets from A to Y in a
5 x 5 matrix using nested for loops. Use num = 5 and ch = 'A'.

Dry Run:
Initially ch = 'A'.
Row 1 prints A B C D E.
Row 2 continues with F G H I J.
Row 3 prints K L M N O.
Row 4 prints P Q R S T.
Row 5 prints U V W X Y.
After each character is printed, ch moves to the next alphabet.

Expected Pattern:
A B C D E
F G H I J
K L M N O
P Q R S T
U V W X Y
*/

public class AlphabetMatrixAToY {
    public static void main(String[] args) {
        // The matrix has 5 rows and 5 columns.
        int num = 5;

        // Start with the uppercase letter A.
        char ch = 'A';

        // Outer loop controls the rows.
        for (int i = 1; i <= num; i++) {
            // Inner loop prints 5 letters in each row.
            for (int j = 1; j <= num; j++) {
                // Print the current alphabet.
                System.out.print(ch + " ");

                // Move to the next alphabet.
                ch++;
            }

            // Start a new line after each row.
            System.out.println();
        }
    }
}
