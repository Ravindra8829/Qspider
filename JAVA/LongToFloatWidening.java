/*
 * Question: Write a Java program to demonstrate widening
 * typecasting from long to float without using the typecasting operator.
 */

public class LongToFloatWidening {
    public static void main(String[] args) {

        // Initialize a long variable.
        long l = 3456L;

        // Automatically convert long into float.
        float f = l;

        // Print the converted value.
        System.out.println(f);
    }
}

/*
 * Logic Explanation:
 *
 * 1. long l = 3456L;
 *    The variable l stores 3456 as a long value.
 *    The suffix L indicates a long literal.
 *
 * 2. float f = l;
 *    Java automatically converts the long value into float.
 *    No explicit typecasting operator is required.
 *
 * 3. System.out.println(f);
 *    The float value is printed as 3456.0.
 *
 * Conclusion:
 *    This is widening typecasting because long can be
 *    converted to float automatically.
 *
 * Output:
 * 3456.0
 */