package patterns;

import java.util.Scanner;

/*
 * Loops #8 - Hollow Rectangle Pattern
 * Prints a rectangle of stars that is empty inside.
 *
 * Input : rows = 3, columns = 4
 * Output:
 *   * * * *
 *   *     *
 *   * * * *
 */
public class HollowRectangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number of rows : ");
        int width = in.nextInt();
        System.out.printf("Enter the number of columns : ");
        int length = in.nextInt();
        isHollowRectangle(width, length);
        in.close();
    }

    static void isHollowRectangle(int width, int length) {
        for (int i = 1; i <= width; i++) {
            for (int j = 1; j <= length; j++) {
                if (i == 1 || i == width || j == 1 || j == length) {
                    System.out.printf("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
