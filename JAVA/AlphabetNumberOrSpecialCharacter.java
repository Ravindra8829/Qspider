
import java.util.Scanner;

// Write a Java program to check whether the given input is an alphabet,
// number, or special character. If it is an alphabet, check uppercase or lowercase.

public class AlphabetNumberOrSpecialCharacter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("It is an uppercase alphabet.");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println("It is a lowercase alphabet.");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("It is a number.");
        } else {
            System.out.println("It is a special character.");
        }
    }
}

/*
Logic Explanation:

1. First, we import the Scanner class to accept input from the user.

2. We create a Scanner object to read a character from the keyboard.

3. We use next().charAt(0) to accept the first character entered by the user.

4. The first if condition checks whether the character is between
   A and Z. If true, it is an uppercase alphabet.

5. The first else-if condition checks whether the character is between
   a and z. If true, it is a lowercase alphabet.

6. The second else-if condition checks whether the character is between
   0 and 9. If true, it is a numeric digit.

7. If none of the above conditions is true, the final else block
   executes and identifies the input as a special character.

8. The program displays the appropriate result.
*/
