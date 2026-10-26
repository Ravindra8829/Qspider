
/*
 * Question: Write a Java program to demonstrate pre-increment
 * and post-increment operators using multiple expressions.
 */

public class IncrementOperatorAssignment {
    public static void main(String[] args) {

        int a = 1;
        int b = a++ + 10;
        int c = ++a + b++ + ++a + ++b;

        a = ++c;
        c++;

        System.out.println(b++ + ++c);
        System.out.println(c++);
        System.out.println(a++);
        System.out.println(++b);
    }
}

/*
 * Logic Explanation:
 *
 * 1. int a = 1;
 *    Initially, a = 1.
 *
 * 2. int b = a++ + 10;
 *    The post-increment operator uses the current value of a (1)
 *    first. So, b = 1 + 10 = 11.
 *    After that, a increases to 2.
 *
 * 3. int c = ++a + b++ + ++a + ++b;
 *    ++a increases a from 2 to 3 and uses 3.
 *    b++ uses 11 first, then b becomes 12.
 *    ++a increases a from 3 to 4 and uses 4.
 *    ++b increases b from 12 to 13 and uses 13.
 *
 *    Therefore, c = 3 + 11 + 4 + 13 = 31.
 *    Current values: a = 4, b = 13, c = 31.
 *
 * 4. a = ++c;
 *    First, c increases from 31 to 32.
 *    Then, 32 is assigned to a.
 *    Current values: a = 32, b = 13, c = 32.
 *
 * 5. c++;
 *    The value of c increases from 32 to 33.
 *    Current values: a = 32, b = 13, c = 33.
 *
 * 6. System.out.println(b++ + ++c);
 *    b++ uses 13, then b becomes 14.
 *    ++c increases c from 33 to 34 and uses 34.
 *    The sum is 13 + 34 = 47.
 *    Output: 47
 *
 * 7. System.out.println(c++);
 *    Prints the current value of c (34), then c becomes 35.
 *    Output: 34
 *
 * 8. System.out.println(a++);
 *    Prints the current value of a (32), then a becomes 33.
 *    Output: 32
 *
 * 9. System.out.println(++b);
 *    First, b increases from 14 to 15.
 *    Then, it prints 15.
 *    Output: 15
 *
 * Final Output:
 * 47
 * 34
 * 32
 * 15
 */
