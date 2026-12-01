package patterns;

import java.util.Scanner;

// Loops #1 - Multiplication Table of n from 1 to 10
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        isMultiplication(in.nextInt());
        in.close();
    }

    static void isMultiplication(int number) {
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d", number, i, number * i);
            System.out.println();
        }
    }
}
