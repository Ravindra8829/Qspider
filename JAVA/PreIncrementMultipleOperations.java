
/*
 * Question: Write a Java program to demonstrate the working of
 * the pre-increment operator using multiple expressions.
 */

public class PreIncrementMultipleOperations {
    public static void main(String[] args) {

        // Initialize variable a.
        int a = 1;

        // Increment a first, then assign its updated value to b.
        int b = ++a;

        // Increment b by 1.
        ++b;

        // Increment a first, then add 10 and assign the result to b.
        b = ++a + 10;

        // Increment b first, then print its updated value.
        System.out.println(++b);

        // Increment a first, then print its updated value.
        System.out.println(++a);

        // Print the current value of a.
        System.out.println(a);

        // Print the current value of b.
        System.out.println(b);
    }
}

/*
 * Logic Explanation:
 *
 * 1. int a = 1;
 *    Initially, a = 1.
 *
 * 2. int b = ++a;
 *    First, a becomes 2. Then b receives 2.
 *    Now, a = 2 and b = 2.
 *
 * 3. ++b;
 *    b increases from 2 to 3.
 *    Now, a = 2 and b = 3.
 *
 * 4. b = ++a + 10;
 *    First, a increases from 2 to 3.
 *    Then 10 is added to 3, giving 13.
 *    This value is assigned to b.
 *    Now, a = 3 and b = 13.
 *
 * 5. System.out.println(++b);
 *    First, b increases from 13 to 14.
 *    Output: 14
 *
 * 6. System.out.println(++a);
 *    First, a increases from 3 to 4.
 *    Output: 4
 *
 * 7. System.out.println(a);
 *    Prints the current value of a.
 *    Output: 4
 *
 * 8. System.out.println(b);
 *    Prints the current value of b.
 *    Output: 14
 *
 * Final Output:
 * 14
 * 4
 * 4
 * 14
 */
