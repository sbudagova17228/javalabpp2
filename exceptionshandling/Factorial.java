package exceptionshandling;
//from hw1
import java.math.BigInteger;
import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (!scanner.hasNextInt()) {
                System.out.println("Error! Enter positive integer.");
                return;
            }

            int n = scanner.nextInt();
            if (n < 0) {
                throw new IllegalArgumentException("Error! Enter positive integer.");
            } else {
                BigInteger factorial = BigInteger.ONE;
                for (int i = 2; i <= n; i++) {
                    factorial = factorial.multiply(BigInteger.valueOf(i));
                }
                System.out.println("Factorial of given number is: " + factorial);
            }
        }
    }
}
