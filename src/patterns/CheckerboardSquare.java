package patterns;

import java.util.Scanner;

/*
 * Loops #13 - 1-2 Checkerboard Square
 * Prints an n x n square where 1 and 2 alternate like a checkerboard.
 *
 * Input : 4
 * Output:
 *   1 2 1 2
 *   2 1 2 1
 *   1 2 1 2
 *   2 1 2 1
 */
public class CheckerboardSquare {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        squareNumber(in.nextInt());
        in.close();
    }

    static void squareNumber(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= number; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.printf("1 ");
                } else {
                    System.out.printf("2 ");
                }
            }
            System.out.println(" ");
        }
    }
}
