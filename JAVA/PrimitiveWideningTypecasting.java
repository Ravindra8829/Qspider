
/*
 * Question: Write a Java program to demonstrate widening
 * typecasting in primitive data types.
 */

public class PrimitiveWideningTypecasting {
    public static void main(String[] args) {

        // Convert byte into short.
        byte a = 10;
        short b = a;
        System.out.println(b);

        // Convert byte into int.
        byte c = 25;
        int d = c;
        System.out.println(d);

        // Convert int into long.
        int e = 350;
        long f = e;
        System.out.println(f);

        // Convert long into double.
        long g = 2500L;
        double h = g;
        System.out.println(h);
    }
}

/*
 * Logic Explanation:
 *
 * 1. byte a = 10;
 *    Variable a stores 10 as a byte.
 *
 * 2. short b = a;
 *    The byte value of a is automatically converted into short.
 *    Therefore, b = 10.
 *
 * 3. byte c = 25;
 *    Variable c stores 25 as a byte.
 *
 * 4. int d = c;
 *    The byte value of c is automatically converted into int.
 *    Therefore, d = 25.
 *
 * 5. int e = 350;
 *    Variable e stores 350 as an int.
 *
 * 6. long f = e;
 *    The int value of e is automatically converted into long.
 *    Therefore, f = 350.
 *
 * 7. long g = 2500L;
 *    Variable g stores 2500 as a long.
 *    The letter L indicates a long literal.
 *
 * 8. double h = g;
 *    The long value of g is automatically converted into double.
 *    Therefore, h = 2500.0.
 *
 * Definition:
 * Widening typecasting is the process of converting a smaller
 * compatible primitive data type into a larger primitive type.
 * It is also called implicit typecasting because Java performs
 * the conversion automatically without an explicit cast.
 *
 * Output:
 * 10
 * 25
 * 350
 * 2500.0
 */
