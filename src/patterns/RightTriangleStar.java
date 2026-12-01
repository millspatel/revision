package patterns;

import java.util.Scanner;

// Loops #3 - Right Triangle Star Pattern
public class RightTriangleStar {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        isRightTriangle(in.nextInt());
        in.close();
    }

    static void isRightTriangle(int number) {
        for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("* ");
            }
            System.out.println();
        }
    }
}
