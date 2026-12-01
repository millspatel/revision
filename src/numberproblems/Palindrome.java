package numberproblems;

import java.util.Scanner;

// Today's Challenge #6 - Palindrome (uses ReverseNumber.reverseNumber)
public class Palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        long number = in.nextLong();
        if (isPalindrome(number)) {
            System.out.printf("%d is a palindrome number ", number);
        } else {
            System.out.printf("%d is not a palindrome number ", number);
        }
        in.close();
    }

    static boolean isPalindrome(long number) {
        return number == ReverseNumber.reverseNumber(number);
    }
}
