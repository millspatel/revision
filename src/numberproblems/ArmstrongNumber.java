package numberproblems;

import java.util.Scanner;

// Today's Challenge #8 - Armstrong Number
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
