
/*
 * Question: Write a Java program to demonstrate the pre-increment
 * operator.
 */

public class PreIncrementOperator {
    public static void main(String[] args) {

        // Initialize variable a with the value 10.
        int a = 10;

        // Increment a by 1 first, then assign its value to b.
        int b = ++a;

        // Display the updated value of a.
        System.out.println(a);

        // Display the value of b.
        System.out.println(b);
    }
}

/*
 * Logic Explanation:
 *
 * 1. First, we initialize variable a with the value 10.
 *
 * 2. In int b = ++a, we use the pre-increment operator (++a).
 *
 * 3. The pre-increment operator increases the value of a by 1
 *    before its value is used in the expression.
 *    Therefore, a changes from 10 to 11.
 *
 * 4. After incrementing, the updated value of a (11) is assigned
 *    to variable b. Therefore, b becomes 11.
 *
 * 5. System.out.println(a) prints 11.
 *
 * 6. System.out.println(b) also prints 11.
 *
 * Definition:
 * In pre-increment, the variable's value is increased by 1 first,
 * and then the updated value is used in the expression.
 *
 * Output:
 * 11
 * 11
 */
