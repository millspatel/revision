package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #11 - Strong Number
 * Checks if a number equals the sum of the factorials of its digits
 * (145 = 1! + 4! + 5!). Uses Factorial.factorialNumber.
 *
 * Input : 145
 * Output: 145 is a Strong number
 */
public class StrongNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the Number :");
        int number = in.nextInt();
        if (isStrong(number)) {
            System.out.printf("%d is a Strong number ", number);
        } else {
            System.out.printf("%d is not a strong number", number);
        }
        in.close();
    }

    static boolean isStrong(int number) {
        int orginalnumber = number;
        long sum = 0;
        if (number <= 0) return false;
        while (number > 0) {
            int reminder = number % 10;
            sum = sum + Factorial.factorialNumber(reminder);
            number = number / 10;
        }
        return sum == orginalnumber;
    }
}
