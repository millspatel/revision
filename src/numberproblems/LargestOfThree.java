package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #2 - Largest of Three
 * Finds the largest of three numbers using nested if-else.
 *
 * Input : a = 3, b = 9, c = 5
 * Output: 9 is the largest number
 */
public class LargestOfThree {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("enter the value of a :");
        int a = in.nextInt();
        System.out.printf("enter the value of b :");
        int b = in.nextInt();
        System.out.printf("enter the value of c :");
        int c = in.nextInt();
        largestThreeNumber(a, b, c);
        in.close();
    }

    static void largestThreeNumber(int a, int b, int c) {
        if (a >= b) {
            if (a >= c) {
                System.out.printf("%d is the largest number ", a);
            } else {
                System.out.printf("%d is the largest number ", c);
            }
        } else {
            if (b >= c) {
                System.out.printf("%d is the largest number ", b);
            } else {
                System.out.printf("%d is the largest number ", c);
            }
        }
    }
}
