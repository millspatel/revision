package patterns;

import java.util.Scanner;

/*
 * Loops #7 - Rectangle Star Pattern
 * Prints a solid rectangle of stars.
 *
 * Input : rows = 3, columns = 4
 * Output:
 *   * * * *
 *   * * * *
 *   * * * *
 */
public class RectangleStar {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number of rows : ");
        int width = in.nextInt();
        System.out.printf("Enter the number of columns : ");
        int length = in.nextInt();
        isRectanglepattern(width, length);
        in.close();
    }

    static void isRectanglepattern(int width, int length) {
        for (int i = 1; i <= width; i++) {
            for (int j = 1; j <= length; j++) {
                System.out.printf("* ");
            }
            System.out.println();
        }
    }
}
