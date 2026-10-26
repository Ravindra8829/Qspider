
/*
 * Question: Write a Java program to demonstrate the working of
 * the post-decrement operator.
 */

public class PostDecrementOperator {
    public static void main(String[] args) {

        // Example 1: Decrement a variable.
        int a = 10;
        a--;
        System.out.println(a);

        // Example 2: Print the value before decrementing.
        int b = 20;
        System.out.println(b--);
        System.out.println(b);

        // Example 3: Assign the current value to another variable.
        int c = 30;
        int d = c--;
        System.out.println(c);
        System.out.println(d);
    }
}

/*
 * Logic Explanation:
 *
 * 1. int a = 10;
 *    Initially, a = 10.
 *
 *    a--;
 *    The value of a decreases by 1.
 *    Now, a = 9.
 *
 *    System.out.println(a);
 *    Output: 9
 *
 * 2. int b = 20;
 *    Initially, b = 20.
 *
 *    System.out.println(b--);
 *    Post-decrement first uses the current value of b.
 *    Therefore, it prints 20.
 *    After printing, b decreases to 19.
 *
 *    System.out.println(b);
 *    Prints the updated value: 19.
 *
 * 3. int c = 30;
 *    Initially, c = 30.
 *
 *    int d = c--;
 *    The current value of c (30) is assigned to d first.
 *    Then c decreases to 29.
 *    Now, c = 29 and d = 30.
 *
 *    System.out.println(c);
 *    Prints 29.
 *
 *    System.out.println(d);
 *    Prints 30.
 *
 * Definition:
 * In post-decrement, the current value is used first.
 * After that, the variable's value decreases by 1.
 *
 * Final Output:
 * 9
 * 20
 * 19
 * 29
 * 30
 */
