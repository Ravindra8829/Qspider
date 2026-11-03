import java.util.Scanner;

// Program to demonstrate switch case using break statement

public class SwitchCaseWithBreak {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking an integer input from the user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // The switch statement checks the value of num
        switch (num) {

            // If num is 1, this case will execute
            case 1:
                System.out.println("ONE");

                // break stops execution and exits the switch
                break;

            // If num is 2, this case will execute
            case 2:
                System.out.println("TWO");

                // break prevents execution of the next case
                break;

            // If num is 3, this case will execute
            case 3:
                System.out.println("THREE");

                // break exits the switch after executing case 3
                break;

            // If no case matches, the default block will execute
            default:
                System.out.println("Invalid num");

                // break exits the switch
                break;
        }

        /*
         * Explanation:
         * 1. The switch statement checks the entered number.
         * 2. Only the matching case is executed.
         * 3. The break statement stops execution from moving
         *    into the next case.
         * 4. If no case matches, the default block executes.
         */
    }
}