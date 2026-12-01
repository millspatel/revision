package patterns;

import java.util.Scanner;

// Loops #11 - Numerical Pyramid Pattern
public class NumericalPyramid {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        numericalPyramid(in.nextInt());
        in.close();
    }

    static void numericalPyramid(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= (number - i); j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.printf("%d ", k);
            }
            System.out.println(" ");
        }
    }
}
