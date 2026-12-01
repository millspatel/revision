package patterns;

import java.util.Scanner;

// Loops #12 - Rotating Number Square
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
