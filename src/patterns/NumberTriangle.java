package patterns;

import java.util.Scanner;

// Loops #4 - Number Triangle Pattern
public class NumberTriangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        isRightTriangleNumber(in.nextInt());
        in.close();
    }

    static void isRightTriangleNumber(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%d ", j);
            }
            System.out.println();
        }
    }
}
