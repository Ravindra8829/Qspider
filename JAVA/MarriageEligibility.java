
import java.util.Scanner;

// Write a Java program to check marriage eligibility based on gender and age.

public class MarriageEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your gender (M/F): ");
        char gender = sc.next().charAt(0);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (gender == 'M' || gender == 'm') {

            if (age >= 28) {
                System.out.println(name + " is eligible for marriage.");
            } else {
                System.out.println(name + " is not eligible for marriage.");
            }

        } else if (gender == 'F' || gender == 'f') {

            if (age >= 25) {
                System.out.println(name + " is eligible for marriage.");
            } else {
                System.out.println(name + " is not eligible for marriage.");
            }

        } else {
            System.out.println("Invalid gender. Please choose a correct gender option.");
        }

        sc.close();
    }
}

/*
Logic Explanation:

1. First, we import the Scanner class to accept input from the user.

2. We create a Scanner object to read the user's name, gender, and age.

3. We use nextLine() to accept the name.

4. We use next().charAt(0) to accept the first character of gender.
   For example, M, m, F, or f.

5. The first if condition checks:
   gender == 'M' || gender == 'm'

   The OR (||) operator means at least one condition must be true.
   Therefore, both uppercase M and lowercase m are accepted.

6. Inside the male condition, we use another if-else statement:
   - If age >= 28, the male is eligible.
   - Otherwise, he is not eligible.

7. The else-if condition checks:
   gender == 'F' || gender == 'f'

   Both uppercase F and lowercase f are accepted.

8. Inside the female condition, we use another if-else statement:
   - If age >= 25, the female is eligible.
   - Otherwise, she is not eligible.

9. The final else block executes when the user enters any character
   other than M, m, F, or f. It displays an invalid gender message.

10. Finally, we close the Scanner object.
*/
