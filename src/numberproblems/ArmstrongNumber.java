package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #8 - Armstrong Number
 * Checks if a number equals the sum of its digits, each raised to the power
 * of the number of digits (153 = 1^3 + 5^3 + 3^3).
 *
 * Input : 153
 * Output: 153 is an armstrong number
 */
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        int number = in.nextInt();
        if (isArmstrong(number)) {
            System.out.printf("%d is an armstrong number ", number);
        } else {
            System.out.printf("%d is not an armstrong number ", number);
        }
        in.close();
    }

    static boolean isArmstrong(int number) {
        int original = number;
        int sum = 0;
        int copynumber = number;
        int count = 0;
        while (copynumber > 0) {
            copynumber = copynumber / 10;
            count++;
        }
        while (number > 0) {
            int reminder = number % 10;
            sum = (int) (sum + Math.pow(reminder, count));
            number = number / 10;
        }
        return sum == original;
    }
}
