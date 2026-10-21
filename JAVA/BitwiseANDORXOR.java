
/*
 * Question:
 * Write a Java program to demonstrate the bitwise AND, OR,
 * and XOR operators using two predefined integer values.
 */

public class BitwiseANDORXOR {
    public static void main(String[] args) {
        int a = 12;
        int b = 10;

        // Bitwise AND (&): Returns 1 when both corresponding bits are 1.
        System.out.println("Bitwise AND: " + (a & b));

        // Bitwise OR (|): Returns 1 when at least one corresponding bit is 1.
        System.out.println("Bitwise OR: " + (a | b));

        // Bitwise XOR (^): Returns 1 when corresponding bits are different.
        System.out.println("Bitwise XOR: " + (a ^ b));
    }
}
