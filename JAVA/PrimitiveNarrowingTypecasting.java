/*
 * Question: Write a Java program to demonstrate narrowing
 * typecasting in primitive data types.
 */

public class PrimitiveNarrowingTypecasting {
    public static void main(String[] args) {

        // Example 1: Convert short into byte.
        short a = 10;
        byte b = (byte) a;
        System.out.println(b);

        // Example 2: Convert int into short.
        int c = 358;
        short d = (short) c;
        System.out.println(d);

        // Example 3: Convert long into int.
        long e = 2500L;
        int f = (int) e;
        System.out.println(f);

        // Example 4: Convert double into long.
        double g = 256.00;
        long h = (long) g;
        System.out.println(h);
    }
}

/*
 * Logic Explanation:
 *
 * 1. short a = 10;
 *    Variable a stores the value 10 as a short.
 *
 *    byte b = (byte) a;
 *    The (byte) typecasting operator converts short into byte.
 *    The value 10 fits within the byte range.
 *    Therefore, b = 10.
 *
 * 2. int c = 358;
 *    Variable c stores the value 358 as an int.
 *
 *    short d = (short) c;
 *    The (short) operator converts int into short.
 *    The value 358 fits within the short range.
 *    Therefore, d = 358.
 *
 * 3. long e = 2500L;
 *    Variable e stores 2500 as a long.
 *
 *    int f = (int) e;
 *    The (int) operator converts long into int.
 *    The value 2500 fits within the int range.
 *    Therefore, f = 2500.
 *
 * 4. double g = 256.00;
 *    Variable g stores 256.00 as a double.
 *
 *    long h = (long) g;
 *    The (long) operator converts double into long.
 *    The fractional part is discarded during conversion.
 *    Therefore, h = 256.
 *
 * Definition:
 * Narrowing typecasting is the process of converting a wider
 * primitive data type into a narrower primitive data type.
 * It requires explicit typecasting using the cast operator.
 *
 * Output:
 * 10
 * 358
 * 2500
 * 256
 */