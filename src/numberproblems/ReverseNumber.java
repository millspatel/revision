package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #5 - Reverse Number
 * Reverses the digits of a number using % 10 and / 10.
 *
 * Input : 1234
 * Output: the reverse of 1234 is 4321
 */
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        long number = in.nextLong();
        long result = reverseNumber(number);
        System.out.printf("the reverse  of %d is %d", number, result);
        in.close();
    }

    static long reverseNumber(long number) {
        long reverse = 0;
        if (number < 0) {
            number = -number;
        }
        while (number > 0) {
            long reminder = number % 10;
            reverse = reverse * 10 + reminder;
            number = number / 10;
        }
        return reverse;
    }
}
