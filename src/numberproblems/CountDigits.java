package numberproblems;

import java.util.Scanner;

// Today's Challenge #12 - Count Digits
public class CountDigits {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the Number :");
        int number = in.nextInt();
        System.out.printf("the count digit of a %d is %d ", number, isCount(number));
        in.close();
    }

    static int isCount(int number) {
        int iscount = 0;
        if (number < 0) {
            number = Math.abs(number);
        }
        if (number == 0) {
            return 1;
        }
        while (number > 0) {
            iscount++;
            number = number / 10;
        }
        return iscount;
    }
}
