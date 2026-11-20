/*
Question:
Write a Java program to demonstrate a method without formal
arguments and without a return type. Create an add() method.
Inside add(), initialize a = 10 and b = 20, calculate their sum,
and call the method from main().

Dry Run:
Step 1: main() method starts.
Step 2: The statement add() calls the add method.
Step 3: Control moves to public static void add().
Step 4: a = 10 and b = 20.
Step 5: result = a + b = 10 + 20 = 30.
Step 6: Print result = 30.
Step 7: Control returns to main().

Expected Output:
Sum = 30
*/

public class AddWithoutArgumentsOrReturn {
    public static void main(String[] args) {
        // Call the add method. Control moves to add().
        add();
    }

    // This method has no formal arguments and returns no value (void).
    public static void add() {
        // Declare and initialize the first number.
        int a = 10;

        // Declare and initialize the second number.
        int b = 20;

        // Add both numbers and store the result.
        int result = a + b;

        // Display the addition result.
        System.out.println("Sum = " + result);
    }
}
