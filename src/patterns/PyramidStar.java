package patterns;

import java.util.Scanner;

/*
 * Loops #6 - Pyramid Star Pattern
 * Prints a centred pyramid of stars with 2i - 1 stars in row i.
 *
 * Input : 4
 * Output:
 *         *
 *       * * *
 *     * * * * *
 *   * * * * * * *
 */
public class PyramidStar {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        isPyramid(in.nextInt());
        in.close();
    }

    static void isPyramid(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= (number - i); j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.printf("* ");
            }
            System.out.println();
        }
    }
}
