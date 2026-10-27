/*
 * Question: Write a Java program to demonstrate narrowing
 * typecasting from float to long.
 */

public class FloatToLongNarrowing {
    public static void main(String[] args) {

        // Initialize a float variable.
        float ff = 3456.00f;

        // Explicitly convert float into long.
        long h = (long) ff;

        // Print the converted value.
        System.out.println(h);
    }
}

/*
 * Logic Explanation:
 *
 * 1. float ff = 3456.00f;
 *    The variable ff stores 3456.00 as a float.
 *    The suffix f indicates a float literal.
 *
 * 2. long h = (long) ff;
 *    The (long) typecasting operator converts the float
 *    value into a long value.
 *
 * 3. The fractional part is discarded during conversion.
 *    Therefore, 3456.00 becomes 3456.
 *
 * 4. System.out.println(h);
 *    The converted value is printed.
 *
 * Conclusion:
 *    This is narrowing typecasting because float is
 *    explicitly converted into long.
 *
 * Output:
 * 3456
 */