import java.util.Scanner;

public class PalindromeNumberSolution {
    public static void main(String[] args) {
        int number = 0;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Enter a number (>=0): ");
            number = scanner.nextInt();
        } while (number < 0);

        if (isPalindrome(number)) {
            System.out.println("The number is a palindrome");
        } else {
            System.out.println("The number isn't a palindrome");
        }

        scanner.close();
    }

    public static boolean isPalindrome(int number) {
        int digit = 0;
        int numberInverted = 0;
        int num = number;

        /*
         * Reuse the number reversal logic from the previous exercise,
         * since a number is a palindrome if it equals its reversed form.
         * Example: 1221 -> 1221 (palindrome), 512 -> 215 (not a palindrome).
         */
        while (number > 0) {
            digit = number % 10;
            numberInverted = numberInverted * 10 + digit;
            number = number / 10;
        }

        if (numberInverted == num) {
            return true;
        }

        return false;
    }
}
