package patterns;

import java.util.Scanner;

/*
 * Loops #5 - Inverted Star Pattern
 * Prints a right triangle of stars upside down.
 *
 * Input : 4
 * Output:
 *   * * * *
 *   * * *
 *   * *
 *   *
 */
public class InvertedStar {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        isRightInvertedTriangle(in.nextInt());
        in.close();
    }

    static void isRightInvertedTriangle(int number) {
        for (int i = number; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("* ");
            }
            System.out.println();
        }
    }
}
