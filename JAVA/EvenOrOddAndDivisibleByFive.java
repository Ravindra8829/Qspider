
public class EvenOrOddAndDivisibleByFive {
    public static void main(String[] args) {
        int num = 10;

        boolean result = ((num % 2 == 0) || (num % 2 != 0)) && (num % 5 == 0);

        System.out.println(result);
    }
}
