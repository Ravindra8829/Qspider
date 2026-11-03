import java.util.Scanner;

// Program to perform calculator operations using switch case

public class CalculatorUsingSwitchCase {
    public static void main(String[] args) {

        // Creating Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Asking the user to enter the first number
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        // Asking the user to enter the second number
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // Asking the user to select an operator
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        // Using switch to perform the selected operation
        switch (operator) {

            // If the operator is +, perform addition
            case '+':
                System.out.println("Addition: " + (num1 + num2));

                // Exits the switch statement
                break;

            // If the operator is -, perform subtraction
            case '-':
                System.out.println("Subtraction: " + (num1 - num2));

                // Exits the switch statement
                break;

            // If the operator is *, perform multiplication
            case '*':
                System.out.println("Multiplication: " + (num1 * num2));

                // Exits the switch statement
                break;

            // If the operator is /, perform division
            case '/':
                // Checking whether the second number is zero
                if (num2 != 0) {
                    System.out.println("Division: " + (num1 / num2));
                } else {
                    // Division by zero is not allowed
                    System.out.println("Cannot divide by zero");
                }

                // Exits the switch statement
                break;

            // If the operator does not match any case
            default:
                System.out.println("Invalid operator");

                // Exits the switch statement
                break;
        }

        /*
         * Explanation:
         *
         * 1. Scanner accepts two numbers and one operator from the user.
         * 2. The operator is stored in a char variable.
         * 3. The switch statement checks which operator was entered.
         * 4. The matching case performs the required calculation.
         * 5. The break statement stops execution after the matching case.
         * 6. In division, an if condition checks whether num2 is zero.
         * 7. The default block executes if the operator is invalid.
         */
    }
}