
/*
 * Question: Write a Java program to demonstrate pre-increment,
 * post-increment, pre-decrement, and post-decrement operators
 * using multiple expressions.
 */

public class IncrementDecrementFinalAssessment {
    public static void main(String[] args) {

        // Initialize variable a with the value 10.
        int a = 10;

        // Post-increment: increase a by 1.
        a++;

        // Calculate b using pre-decrement, post-increment,
        // and pre-increment operators.
        int b = (--a) + 10 + (a++) + (++a);

        // Calculate c using decrement and increment operators.
        int c = (--b) + (a++) + (a--) + (b++);

        // Post-decrement: decrease c by 1.
        c--;

        // Demonstrate increment and decrement operations on a.
        System.out.println((a++) + (a--) + (++a) + (--a));

        // Demonstrate increment and decrement operations on b.
        System.out.println((b++) + (b--) + (++b) + (--b));

        // Demonstrate increment and decrement operations on c.
        System.out.println((c++) + (c--) + (++c) + (--c));

        // Use operations on a, b, and c in the same expression.
        System.out.println((a++) + (b--) + (++c) + (--c));

        // Print the final values of all three variables.
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}

/*
 * Logic Explanation:
 *
 * 1. int a = 10;
 *    Initially, a = 10.
 *
 * 2. a++;
 *    Post-increment increases a from 10 to 11.
 *
 * 3. int b = (--a) + 10 + (a++) + (++a);
 *    --a decreases a to 10 and uses 10.
 *    a++ uses 10, then increases a to 11.
 *    ++a increases a to 12 and uses 12.
 *    Therefore, b = 10 + 10 + 10 + 12 = 42.
 *    Now a = 12 and b = 42.
 *
 * 4. int c = (--b) + (a++) + (a--) + (b++);
 *    --b decreases b to 41 and uses 41.
 *    a++ uses 12, then a becomes 13.
 *    a-- uses 13, then a becomes 12.
 *    b++ uses 41, then b becomes 42.
 *    Therefore, c = 41 + 12 + 13 + 41 = 107.
 *    Now a = 12, b = 42, and c = 107.
 *
 * 5. c--;
 *    c decreases from 107 to 106.
 *
 * 6. First print statement:
 *    a++ uses 12, then a becomes 13.
 *    a-- uses 13, then a becomes 12.
 *    ++a increases a to 13 and uses 13.
 *    --a decreases a to 12 and uses 12.
 *    Result = 12 + 13 + 13 + 12 = 50.
 *
 * 7. Second print statement:
 *    b++ uses 42, then b becomes 43.
 *    b-- uses 43, then b becomes 42.
 *    ++b increases b to 43 and uses 43.
 *    --b decreases b to 42 and uses 42.
 *    Result = 42 + 43 + 43 + 42 = 170.
 *
 * 8. Third print statement:
 *    c++ uses 106, then c becomes 107.
 *    c-- uses 107, then c becomes 106.
 *    ++c increases c to 107 and uses 107.
 *    --c decreases c to 106 and uses 106.
 *    Result = 106 + 107 + 107 + 106 = 426.
 *
 * 9. Fourth print statement:
 *    a++ uses 12, then a becomes 13.
 *    b-- uses 42, then b becomes 41.
 *    ++c increases c to 107 and uses 107.
 *    --c decreases c to 106 and uses 106.
 *    Result = 12 + 42 + 107 + 106 = 267.
 *
 * 10. Final variable values:
 *     a = 13
 *     b = 41
 *     c = 106
 *
 * Final Output:
 * 50
 * 170
 * 426
 * 267
 * 13
 * 41
 * 106
 */
