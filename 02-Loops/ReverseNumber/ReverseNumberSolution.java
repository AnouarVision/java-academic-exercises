import java.util.Scanner;

public class ReverseNumberSolution {
    public static void main(String[] args) {
        int number = 0;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Enter a number (>=0): ");
            number = scanner.nextInt();
        } while (number < 0);

        System.out.println("The inverted number of " + number + " is: " + reverseNumber(number));

        scanner.close();
    }

    public static int reverseNumber(int number) {
        int numberInverted = 0;
        int digit = 0;
        /*
         * Core idea: 512 -> 215
         * Extract the digits from right to left and prepend each one
         * to the reversed result: 2 -> 21 -> 215.
        */
        while (number > 0) {
            digit = number % 10;
            numberInverted = numberInverted * 10 + digit;
            number = number / 10;
        }
        return numberInverted;
    }
}
