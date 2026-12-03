package patterns;

import java.util.Scanner;

/*
 * Loops #2 - Sum of First N Numbers
 * Adds 1 + 2 + ... + n using a loop.
 *
 * Input : 4
 * Output: the sum of first 4 is 10
 */
public class SumOfFirstN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        int number = in.nextInt();
        System.out.printf("the sum of first %d is %d%n", number, isFirst(number));
        in.close();
    }

    static int isFirst(int number) {
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            sum = sum + i;
        }
        return sum;
    }
}
