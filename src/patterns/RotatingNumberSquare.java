package patterns;

import java.util.Scanner;

/*
 * Loops #12 - Rotating Number Square
 * Prints an n x n square where each row starts one number later and wraps around.
 *
 * Input : 4
 * Output:
 *   1 2 3 4
 *   2 3 4 1
 *   3 4 1 2
 *   4 1 2 3
 */
public class RotatingNumberSquare {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        numberSquare(in.nextInt());
        in.close();
    }

    static void numberSquare(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = i; j <= number; j++) {
                System.out.printf("%d ", j);
            }
            for (int k = 1; k <= (i - 1); k++) {
                System.out.printf("%d ", k);
            }
            System.out.println(" ");
        }
    }
}
