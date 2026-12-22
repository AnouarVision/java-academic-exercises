import java.util.Scanner;

public class PrimeNumberSolution {
    public static void main(String[] args) {
        int number = 0;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Enter a number (>=0): ");
            number = scanner.nextInt();
        } while (number < 0);

        if (isPrime(number)) {
            System.out.println("The number is prime");
        } else {
            System.out.println("The number isn't prime");
        }
        scanner.close();
    }

    public static boolean isPrime(int number) {
        if (number == 0 || number == 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
