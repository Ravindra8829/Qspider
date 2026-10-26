
/*
 * Question: Write a Java program to demonstrate pre-increment
 * and post-increment operators using multiple expressions.
 */

public class IncrementOperatorAssignment2 {
    public static void main(String[] args) {

        // Initialize variable a with the value 10.
        int a = 10;

        // Post-increment: a becomes 11.
        a++;

        // Pre-increment a, perform calculations, then post-increment a.
        int b = ++a + 20 - 5 + a++;

        // Use pre-increment and post-increment on a and b.
        int c = ++b + 30 + a++ + b++ + ++a;

        // Increment a first, then add 10 and assign the result to c.
        c = ++a + 10;

        // Use post-increment and pre-increment in the expressions.
        System.out.println(a++ + ++a); // 34
        System.out.println(b++ + ++b); // 84
        System.out.println(c++ + ++c); // 54

        // Print the final values of the variables.
        System.out.println(a); // 18
        System.out.println(b); // 43
        System.out.println(c); // 28
    }
}

/*
 * Logic Explanation:
 *
 * 1. int a = 10;
 *    Initially, a = 10.
 *
 * 2. a++;
 *    Post-increment increases a by 1.
 *    Now, a = 11.
 *
 * 3. int b = ++a + 20 - 5 + a++;
 *    ++a increases a to 12 and uses 12.
 *    20 - 5 = 15.
 *    a++ uses 12, then increases a to 13.
 *    Therefore, b = 12 + 20 - 5 + 12 = 39.
 *    Now, a = 13 and b = 39.
 *
 * 4. int c = ++b + 30 + a++ + b++ + ++a;
 *    ++b increases b to 40 and uses 40.
 *    a++ uses 13, then a becomes 14.
 *    b++ uses 40, then b becomes 41.
 *    ++a increases a to 15 and uses 15.
 *    Therefore, c = 40 + 30 + 13 + 40 + 15 = 138.
 *    Now, a = 15, b = 41 and c = 138.
 *
 * 5. c = ++a + 10;
 *    ++a increases a from 15 to 16.
 *    c = 16 + 10 = 26.
 *    Now, a = 16, b = 41 and c = 26.
 *
 * 6. System.out.println(a++ + ++a);
 *    a++ uses 16, then a becomes 17.
 *    ++a increases a to 18 and uses 18.
 *    Result = 16 + 18 = 34.
 *    Output: 34
 *
 * 7. System.out.println(b++ + ++b);
 *    b++ uses 41, then b becomes 42.
 *    ++b increases b to 43 and uses 43.
 *    Result = 41 + 43 = 84.
 *    Output: 84
 *
 * 8. System.out.println(c++ + ++c);
 *    c++ uses 26, then c becomes 27.
 *    ++c increases c to 28 and uses 28.
 *    Result = 26 + 28 = 54.
 *    Output: 54
 *
 * 9. The remaining statements print the current variable values:
 *    a = 18
 *    b = 43
 *    c = 28
 *
 * Final Output:
 * 34
 * 84
 * 54
 * 18
 * 43
 * 28
 */
