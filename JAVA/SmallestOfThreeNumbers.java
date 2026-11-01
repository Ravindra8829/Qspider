
import java.util.Scanner;

// Write a Java program to find the smallest of three numbers using else-if ladder.

public class SmallestOfThreeNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        if (a < b && a < c) {
            System.out.println(a + " is the smallest number.");
        } else if (b < a && b < c) {
            System.out.println(b + " is the smallest number.");
        } else if (c < a && c < b) {
            System.out.println(c + " is the smallest number.");
        } else {
            System.out.println("Two or more numbers have the same smallest value.");
        }

        sc.close();
    }
}

/*
Logic Explanation:

1. First, we import the Scanner class to accept input from the user.

2. We create a Scanner object and accept three integer values:
   a, b, and c.

3. The first if condition checks whether a is smaller than both b and c.
   We use the AND (&&) operator because both conditions must be true.

4. If the first condition is false, the first else-if checks whether
   b is smaller than both a and c.

5. If the second condition is also false, the next else-if checks
   whether c is smaller than both a and b.

6. If none of these conditions is true, the final else block executes.
   This handles cases where two or more numbers share the smallest value.

7. Finally, we close the Scanner object.
*/
