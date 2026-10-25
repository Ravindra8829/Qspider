
/*
 * Question: Write a Java program to find the greatest of three
 * numbers using the conditional (ternary) operator.
 */

public class GreatestOfThreeNumbers {
    public static void main(String[] args) {

        // Initialize three integer variables.
        int a = 40;
        int b = 20;
        int c = 87;

        // Find the greatest number using the nested conditional operator.
        int res = (a > b ? (a > c ? a : c) : (b > c ? b : c));

        // Display the greatest number.
        System.out.println("The greatest number is: " + res);

        // By using logical operators (&&) with the conditional operator:
        // int res2 = (a > b && a > c) ? a : (b > c ? b : c);
        // System.out.println("The greatest number is: " + res2);
    }
}

/*
 * Logic Explanation:
 *
 * 1. First, we initialize three integer variables:
 *    a = 40, b = 20, and c = 87.
 *
 * 2. The expression (a > b ? (a > c ? a : c) : (b > c ? b : c))
 *    uses nested conditional operators to compare all three numbers.
 *
 * 3. First, Java checks whether a > b.
 *
 *    If true, Java checks whether a > c.
 *    If that is true, a is selected; otherwise, c is selected.
 *
 *    If a > b is false, Java checks whether b > c.
 *    If that is true, b is selected; otherwise, c is selected.
 *
 * 4. The selected greatest value is stored in the variable res.
 *
 * 5. Finally, System.out.println() displays the result.
 *
 * 6. The alternative approach using the logical AND operator (&&)
 *    is commented out, so it does not execute.
 *
 * Output:
 * The greatest number is: 87
 */
