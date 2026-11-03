import java.util.Scanner;

// Program to select a language for customer care support using switch case

public class CustomerCareLanguageSelection {
    public static void main(String[] args) {

        // Creating Scanner object to accept input from the user
        Scanner sc = new Scanner(System.in);

        // Displaying language options
        System.out.println("Welcome to Customer Care Support");
        System.out.println("Select your preferred language:");
        System.out.println("1. English");
        System.out.println("2. Hindi");
        System.out.println("3. Gujarati");
        System.out.println("4. Marathi");

        // Asking the user to enter a language choice
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        // Checking the selected language using switch case
        switch (choice) {

            // If the user selects 1, English is selected
            case 1:
                System.out.println("You selected English.");
                System.out.println("Connecting to customer care in English...");
                break;

            // If the user selects 2, Hindi is selected
            case 2:
                System.out.println("You selected Hindi.");
                System.out.println("Connecting to customer care in Hindi...");
                break;

            // If the user selects 3, Gujarati is selected
            case 3:
                System.out.println("You selected Gujarati.");
                System.out.println("Connecting to customer care in Gujarati...");
                break;

            // If the user selects 4, Marathi is selected
            case 4:
                System.out.println("You selected Marathi.");
                System.out.println("Connecting to customer care in Marathi...");
                break;

            // If the user enters a number other than 1, 2, 3, or 4
            default:
                System.out.println("Invalid language selection.");
                break;
        }

        /*
         * Explanation:
         *
         * 1. Scanner takes the language choice from the user.
         * 2. The choice is stored in an integer variable.
         * 3. The switch statement checks the entered choice.
         * 4. Each case represents a different language.
         * 5. The matching case displays the selected language.
         * 6. The break statement exits the switch.
         * 7. The default block executes for an invalid choice.
         */
    }
}