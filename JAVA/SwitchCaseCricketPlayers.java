import java.util.Scanner;

// Program to print the cricket player name based on jersey number

public class SwitchCaseCricketPlayers {
    public static void main(String[] args) {

        // Creating a Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Asking the user to enter a jersey number
        System.out.print("Enter the jersey number: ");

        // Storing the entered jersey number in an integer variable
        int jerseyNumber = sc.nextInt();

        // Checking the jersey number using the switch statement
        switch (jerseyNumber) {

            // If the jersey number is 18, print Virat Kohli
            case 18:
                System.out.println("Player Name: Virat Kohli");

                // Exits the switch after executing this case
                break;

            // If the jersey number is 7, print MS Dhoni
            case 7:
                System.out.println("Player Name: MS Dhoni");

                // Stops execution from moving to the next case
                break;

            // If the jersey number is 45, print Rohit Sharma
            case 45:
                System.out.println("Player Name: Rohit Sharma");

                // Exits the switch after executing this case
                break;

            // If the entered jersey number does not match any case
            default:
                System.out.println("Player not found");

                // Exits the switch statement
                break;
        }

        /*
         * Explanation:
         *
         * 1. Scanner is used to accept input from the user.
         * 2. The jersey number is stored in the jerseyNumber variable.
         * 3. The switch statement compares jerseyNumber with each case.
         * 4. When a matching case is found, the player name is printed.
         * 5. The break statement stops the switch after that case.
         * 6. If no jersey number matches, the default block executes.
         */
    }
}