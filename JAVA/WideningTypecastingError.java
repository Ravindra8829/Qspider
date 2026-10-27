
/*
 * Question: Write a Java program to demonstrate the compile-time
 * error that occurs when converting float to long using
 * implicit typecasting.
 */

public class WideningTypecastingError {
    public static void main(String[] args) {

        float f = 25.89f;

        // Compile-time error: float cannot be converted to long implicitly.
        long l = f;

        System.out.println(l);
    }
}

/*
 * Logic Explanation:
 *
 * 1. float f = 25.89f;
 *    The variable f stores 25.89 as a float.
 *    The suffix 'f' identifies the value as a float literal.
 *
 * 2. long l = f;
 *    This statement causes a compile-time error because Java
 *    does not automatically convert float to long.
 *
 *    Although long uses 8 bytes and float uses 4 bytes,
 *    the conversion is considered narrowing because converting
 *    a floating-point value to an integer type can lose the
 *    fractional part and potentially change the value.
 *
 * 3. System.out.println(l);
 *    This statement cannot execute because the program fails
 *    to compile at the previous assignment.
 *
 * Conclusion:
 *    float to long requires explicit typecasting.
 */
