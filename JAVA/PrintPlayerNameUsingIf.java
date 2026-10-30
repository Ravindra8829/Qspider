/*
 * Question: Write a Java program to print the player name
 * based on the given jersey number using the simple if statement.
 */

public class PrintPlayerNameUsingIf {
    public static void main(String[] args) {

        // Initialize the jersey number.
        int jerseyNumber = 7;

        // Check whether the jersey number is 7.
        if (jerseyNumber == 7) {

            // Print the player name if the condition is true.
            System.out.println("Player Name: MS Dhoni");
        }
    }
}

/*
 * Logic Explanation:
 *
 * 1. int jerseyNumber = 7;
 *    We initialize an integer variable with jersey number 7.
 *
 * 2. if (jerseyNumber == 7)
 *    The if statement checks whether the jersey number is 7.
 *    The == operator compares the two values.
 *
 * 3. If the condition is true:
 *    Java enters the if block and prints MS Dhoni.
 *
 * 4. If the condition is false:
 *    Java skips the if block, and no player name is printed.
 *
 * Definition:
 * The simple if statement executes a set of instructions
 * only when the given condition is true.
 *
 * Output:
 * Player Name: MS Dhoni
 */
