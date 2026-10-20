
/*
 * Question:
 * Write a Java program to check whether a given number is odd
 * and divisible by 3 using the AND (&&) logical operator.
 */

public class OddAndDivisibleByThree {
    public static void main(String[] args) {

        int num = 9;

        System.out.println((num % 2 != 0) && (num % 3 == 0));
    }
}
