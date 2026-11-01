
import java.util.Scanner;

// Write a Java program to find the greatest of six numbers using else-if ladder.

public class GreatestOfSixNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        System.out.print("Enter fourth number: ");
        int d = sc.nextInt();

        System.out.print("Enter fifth number: ");
        int e = sc.nextInt();

        System.out.print("Enter sixth number: ");
        int f = sc.nextInt();

        if (a > b && a > c && a > d && a > e && a > f) {
            System.out.println(a + " is the greatest number.");
        } else if (b > a && b > c && b > d && b > e && b > f) {
            System.out.println(b + " is the greatest number.");
        } else if (c > a && c > b && c > d && c > e && c > f) {
            System.out.println(c + " is the greatest number.");
        } else if (d > a && d > b && d > c && d > e && d > f) {
            System.out.println(d + " is the greatest number.");
        } else if (e > a && e > b && e > c && e > d && e > f) {
            System.out.println(e + " is the greatest number.");
        } else if (f > a && f > b && f > c && f > d && f > e) {
            System.out.println(f + " is the greatest number.");
        } else {
            System.out.println("Two or more numbers have the same greatest value.");
        }

        sc.close();
    }
}

/*
Logic Explanation:

1. First, we import the Scanner class to accept input from the user.

2. We create a Scanner object and accept six integer values:
   a, b, c, d, e, and f.

3. The first if condition checks whether a is greater than
   all the remaining five numbers.

4. If the first condition is false, the first else-if checks
   whether b is greater than all the other five numbers.

5. Similarly, the remaining else-if conditions check whether
   c, d, e, or f is greater than all the other five numbers.

6. We use the AND (&&) operator because all five comparisons
   must be true to identify a number as the greatest.

7. If none of the conditions is true, the final else block
   executes. This handles cases where two or more numbers
   share the greatest value.

8. Finally, we close the Scanner object.
*/
