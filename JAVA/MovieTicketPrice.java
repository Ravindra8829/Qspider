import java.util.Scanner;

// Program to check movie ticket price using switch case

public class MovieTicketPrice {
    public static void main(String[] args) {

        // Creating Scanner object to accept input from the user
        Scanner sc = new Scanner(System.in);

        // Displaying movie ticket categories
        System.out.println("Welcome to Movie Ticket Booking");
        System.out.println("Select your ticket category:");
        System.out.println("1. Silver");
        System.out.println("2. Gold");
        System.out.println("3. Platinum");
        System.out.println("4. Recliner");

        // Asking the user to select a ticket category
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        // Checking the selected category using switch case
        switch (choice) {

            // If the user selects Silver, ticket price is 150
            case 1:
                System.out.println("Ticket Category: Silver");
                System.out.println("Ticket Price: Rs. 150");
                break;

            // If the user selects Gold, ticket price is 250
            case 2:
                System.out.println("Ticket Category: Gold");
                System.out.println("Ticket Price: Rs. 250");
                break;

            // If the user selects Platinum, ticket price is 350
            case 3:
                System.out.println("Ticket Category: Platinum");
                System.out.println("Ticket Price: Rs. 350");
                break;

            // If the user selects Recliner, ticket price is 500
            case 4:
                System.out.println("Ticket Category: Recliner");
                System.out.println("Ticket Price: Rs. 500");
                break;

            // If the user enters an invalid category
            default:
                System.out.println("Invalid ticket category.");
                break;
        }

        /*
         * Explanation:
         *
         * 1. Scanner accepts the ticket category from the user.
         * 2. The selected category is stored in the choice variable.
         * 3. The switch statement compares choice with each case.
         * 4. Each case displays the ticket category and its price.
         * 5. The break statement exits the switch after a matching case.
         * 6. The default block displays a message for invalid choices.
         */
    }
}