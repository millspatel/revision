package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #21 - Odd Even Sum
 * Adds the odd numbers and subtracts the even numbers: 1 - 2 + 3 - 4 + ... n.
 *
 * Input : 5
 * Output: Sum of 1-2+3-... up to 5 = 3
 */
public class OddEvenSum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the Number : ");
        int number = in.nextInt();
        if (number <= 0) {
            System.out.println("Enter a positive number");
        } else {
            System.out.printf("Sum of 1-2+3-... up to %d = %d%n", number, sumOddEven(number));
        }
        in.close();
    }

    static int sumOddEven(int number) {
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            if (i % 2 != 0) {
                sum = sum + i;
            } else {
                sum = sum - i;
            }
        }
        return sum;
    }
}
