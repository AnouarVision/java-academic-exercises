import java.util.Scanner;

public class CountEvenDigitsSolution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        System.out.println("The number of even digits in " + number + " is: " + even(number));

        scanner.close();
    }

    public static int even(int number) {
        int evenDigits = 0;

        if (number == 0) {
            return 1;
        }

        while (number != 0) {
            int digit = number % 10;
            number = number / 10;

            if (digit % 2 == 0) {
                evenDigits++;
            }
        }

        return evenDigits;
    }
}
