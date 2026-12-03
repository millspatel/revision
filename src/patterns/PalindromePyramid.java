package patterns;

import java.util.Scanner;

/*
 * Loops #14 - Palindrome Number Pyramid
 * Prints a centred pyramid where each row counts up to i and back down.
 *
 * Input : 4
 * Output:
 *      1
 *     121
 *    12321
 *   1234321
 */
public class PalindromePyramid {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        numericalPyramid3(in.nextInt());
        in.close();
    }

    static void numericalPyramid3(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= (number - i); j++) {
                System.out.print(" ");
            }
            for (int l = 1; l <= i; l++) {
                System.out.printf("%d", l);
            }
            for (int m = i - 1; m >= 1; m--) {
                System.out.printf("%d", m);
            }
            System.out.println();
        }
    }
}
