
import java.util.Scanner;

// Write a Java program to check whether a given number is positive or negative.
// If the number is positive, check whether it is even or odd.

public class PositiveEvenOrOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("The number is positive.");

            if (num % 2 == 0) {
                System.out.println("The number is even.");
            } else {
                System.out.println("The number is odd.");
            }

        } else {
            System.out.println("The number is negative or zero.");
        }

        sc.close();
    }
}

/*
Logic Explanation:

1. First, we import the Scanner class to accept input from the user.

2. We create a Scanner object to read an integer from the keyboard.

3. The first if condition checks whether the number is greater than zero.
   - If true, the number is positive.
   - If false, the number is negative or zero.

4. Inside the first if block, we write another if-else statement.
   This is called nested if because one if statement is written
   inside another if block.

5. The inner if condition checks whether num % 2 == 0.
   - If true, the number is even.
   - Otherwise, the number is odd.

6. The even-or-odd condition executes only when the number is positive.

7. Finally, we close the Scanner object.
*/
