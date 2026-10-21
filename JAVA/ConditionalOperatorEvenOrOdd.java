
/*
 * Question:
 * Write a Java program to check whether a predefined number
 * is even or odd using the conditional (ternary) operator.
 */

public class ConditionalOperatorEvenOrOdd {
    public static void main(String[] args) {
        int num = 6;

        String res = ((num % 2 == 0) ? "Even" : "Odd");

        System.out.println("Result: " + res);

        /*
         * Another way to write the same logic:
         *
         * System.out.println((num % 2 == 0) ? "Even" : "Odd");
         *
         * This prints the result directly without storing it
         * in a String variable.
         *
         * The following statement gives a compile-time error (CTE)
         * because the conditional operator returns a char in one
         * branch and a String in the other branch.
         *
         * System.out.println((num % 2 == 0) ? 'E' : "Odd");
         *
         * String res2 = ((num % 2 == 0) ? 'E' : "Odd"); // CTE
         */
    }
}
