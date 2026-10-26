
/*
 * Question: Write a Java program to demonstrate the working of
 * the pre-decrement operator.
 */

public class PreDecrementOperator {
    public static void main(String[] args) {

        // Example 1: Decrement a variable.
        int a = 10;
        --a;
        System.out.println(a);

        // Example 2: Decrement before printing.
        int b = 20;
        System.out.println(--b);
        System.out.println(b);

        // Example 3: Decrement before assigning the value.
        int c = 30;
        int d = --c;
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
 *    --a;
 *    The pre-decrement operator decreases a by 1.
 *    Now, a = 9.
 *
 *    System.out.println(a);
 *    Output: 9
 *
 * 2. int b = 20;
 *    Initially, b = 20.
 *
 *    System.out.println(--b);
 *    First, b decreases from 20 to 19.
 *    Then, the updated value 19 is printed.
 *
 *    System.out.println(b);
 *    Prints the current value: 19.
 *
 * 3. int c = 30;
 *    Initially, c = 30.
 *
 *    int d = --c;
 *    First, c decreases from 30 to 29.
 *    Then, the updated value 29 is assigned to d.
 *    Now, c = 29 and d = 29.
 *
 *    System.out.println(c);
 *    Prints 29.
 *
 *    System.out.println(d);
 *    Prints 29.
 *
 * Definition:
 * In pre-decrement, the variable's value decreases by 1 first,
 * and then the updated value is used in the expression.
 *
 * Final Output:
 * 9
 * 19
 * 19
 * 29
 * 29
 */
