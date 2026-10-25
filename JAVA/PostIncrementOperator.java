
/*
 * Question: Write a Java program to demonstrate the post-increment
 * operator.
 */

public class PostIncrementOperator {
    public static void main(String[] args) {

        // Initialize an integer variable.
        int a = 10;

        // Display the current value first, then increment a by 1.
        System.out.println(a++);

        // Display the updated value of a.
        System.out.println(a);
    }
}

/*
 * Logic Explanation:
 *
 * 1. First, we initialize the variable a with the value 10.
 *
 * 2. In System.out.println(a++), the post-increment operator (++)
 *    first uses the current value of a, which is 10.
 *
 * 3. Therefore, 10 is printed first. After that, the value of a
 *    increases by 1, so a becomes 11.
 *
 * 4. In the next statement, System.out.println(a) prints the
 *    updated value, which is 11.
 *
 * Definition:
 * In post-increment, the current value is used first, and then
 * the variable's value is increased by 1.
 *
 * Output:
 * 10
 * 11
 */
