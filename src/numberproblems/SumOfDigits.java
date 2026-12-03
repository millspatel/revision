package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #4 - Sum of Digits
 * Adds up all the digits of a number.
 *
 * Input : 1234
 * Output: the sum of digit of 1234 is 10
 */
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        int number = in.nextInt();
        int result = sumOfDigits(number);
        System.out.printf("the sum of digit of %d is %d", number, result);
        in.close();
    }

    static int sumOfDigits(int number) {
        int sum = 0;
        if (number < 0) {
            number = -number;
        }
        while (number > 0) {
            int reminder = number % 10;
            sum = sum + reminder;
            number = number / 10;
        }
        return sum;
    }
}
