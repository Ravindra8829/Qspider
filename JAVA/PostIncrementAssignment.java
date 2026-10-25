
/*
 * Question: Write a Java program to demonstrate the post-increment
 * operator by assigning the value of a++ to another variable.
 */

public class PostIncrementAssignment {
    public static void main(String[] args) {

        // Initialize variable a with the value 10.
        int a = 10;

        // Assign the current value of a to b, then increment a by 1.
        int b = a++;

        // Display the updated value of a.
        System.out.println(a);

        // Display the value assigned to b.
        System.out.println(b);
    }
}

/*
 * Logic Explanation:
 *
 * 1. First, a is initialized with the value 10.
 *
 * 2. In int b = a++, the post-increment operator is used.
 *
 * 3. First, the current value of a (10) is assigned to b.
 *    Therefore, b becomes 10.
 *
 * 4. After assigning the value to b, a is incremented by 1.
 *    Therefore, a becomes 11.
 *
 * 5. System.out.println(a) prints 11.
 *
 * 6. System.out.println(b) prints 10 because b received the
 *    original value of a before the increment.
 *
 * Output:
 * 11
 * 10
 */
