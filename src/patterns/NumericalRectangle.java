package patterns;

import java.util.Scanner;

/*
 * Loops #9 - Numerical Rectangle Pattern
 * Prints an n x n square where every row is 1 2 ... n.
 *
 * Input : 4
 * Output:
 *   1 2 3 4
 *   1 2 3 4
 *   1 2 3 4
 *   1 2 3 4
 */
public class NumericalRectangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        numberRectangle2(in.nextInt());
        in.close();
    }

    static void numberRectangle2(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= number; j++) {
                System.out.printf("%d ", j);
            }
            System.out.println(" ");
        }
    }
}
