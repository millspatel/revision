package numberproblems;

import java.util.Scanner;

// Today's Challenge #10 - Perfect Number
public class PerfectNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        int number = in.nextInt();
        if (perfectNumber(number)) {
            System.out.printf("%d is a perfect number ", number);
        } else {
            System.out.printf("%d is not a perfect number ", number);
        }
        in.close();
    }

    static boolean perfectNumber(int number) {
        if (number <= 0) {
            return false;
        }
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum = sum + i;
            }
        }
        return sum == number;
    }
}
