
/*
 * Question:
 * Write a Java program to demonstrate the use of the OR (||) logical operator
 * to check whether at least one of two conditions is true.
 */

public class LogicalOROperator {
    public static void main(String[] args) {

        // Girl's requirements
        double Expected_Salary = 100000.00;
        double Expected_Assets = 10000000.00;

        // Dinga's details
        double Dinga_Salary = 25000.00;
        double Dinga_Assets = 70000000.00;

        boolean match = (Dinga_Salary >= Expected_Salary)
                     || (Dinga_Assets >= Expected_Assets);

        System.out.println("Match found: " + match);
    }
}
