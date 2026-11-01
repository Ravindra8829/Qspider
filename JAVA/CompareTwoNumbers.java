
import java.util.Scanner;

// Write a Java program to compare two numbers using else-if ladder.

public class CompareTwoNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println(a + " is greater than " + b);
        } else if (a < b) {
            System.out.println(a + " is smaller than " + b);
        } else if (a == b) {
            System.out.println("Both numbers are equal.");
        }

        sc.close();
    }
}

/*
Logic Explanation:

1. First, we import the Scanner class to accept input from the user.

2. We create a Scanner object and accept two integer values, a and b.

3. The first if condition checks whether a is greater than b.
   If true, it prints that a is greater.

4. If the first condition is false, the else-if condition checks
   whether a is smaller than b.
   If true, it prints that a is smaller.

5. If both previous conditions are false, the next else-if checks
   whether a is equal to b.
   If true, it prints that both numbers are equal.

6. Only the first matching condition in the else-if ladder executes.

7. Finally, we close the Scanner object.
*/
