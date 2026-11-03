
import java.util.Scanner;

// Write a Java program to demonstrate switch case without break.

public class SwitchCaseWithoutBreak {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                System.out.println("ONE");

            case 2:
                System.out.println("TWO");

            case 3:
                System.out.println("THREE");

            default:
                System.out.println("Invalid num");
        }
    }
}

/*
Logic Explanation:

1. First, we import the Scanner class to accept input from the user.

2. We create a Scanner object and accept an integer value in the
   variable num.

3. The switch statement checks the value of num.

4. If num is 1, execution starts from case 1.
   Since there is no break statement, Java continues executing
   case 2, case 3, and default.

5. If num is 2, execution starts from case 2.
   Java then executes case 3 and default.

6. If num is 3, execution starts from case 3.
   Java then executes default.

7. If num is any other value, no case matches.
   Therefore, only the default statement executes.

8. This behavior is called fall-through.
   Without break, Java continues executing the statements
   of the following cases until the switch block ends.
*/
