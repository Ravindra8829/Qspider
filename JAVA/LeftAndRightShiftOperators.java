
/*
 * Question:
 * Write a Java program to demonstrate the left shift and
 * right shift operators using predefined byte variables.
 */

public class LeftAndRightShiftOperators {
    public static void main(String[] args) {
        byte a = 5;
        byte b = 20;

        // Left shift (<<): Shifts bits to the left by 2 positions.
        // For positive numbers, this is equivalent to multiplying by 2^2.
        System.out.println("Left Shift: " + (a << 2));

        // Right shift (>>): Shifts bits to the right by 2 positions.
        // For positive numbers, this is equivalent to integer division by 2^2.
        System.out.println("Right Shift: " + (b >> 2));
    }
}
