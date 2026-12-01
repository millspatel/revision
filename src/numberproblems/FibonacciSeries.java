package numberproblems;

import java.util.Scanner;

// Today's Challenge #9 - Fibonacci Series
public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter how many numbers : ");
        int n = in.nextInt();
        fibonacciSeries(n);
        in.close();
    }

    static void fibonacciSeries(int n) {
        long previous = 0;
        long current = 1;
        for (int i = 1; i <= n; i++) {
            System.out.printf("%d ", previous);
            long next = previous + current;
            previous = current;
            current = next;
        }
    }
}
