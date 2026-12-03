package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #7 - Prime Number
 * Checks if a number has exactly two divisors (1 and itself),
 * testing divisors only up to its square root.
 *
 * Input : 7
 * Output: 7 is a prime number
 */
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("enter the number : ");
        int number = in.nextInt();
        if (isPrime(number)) {
            System.out.printf("%d is  a prime number  ", number);
        } else {
            System.out.printf("%d is not a prime number ", number);
        }
        in.close();
    }

    static boolean isPrime(int number) {
        int count = 0;
        for (int i = 1; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                count++;
                if (number / i != i) {
                    count++;
                }
            }
        }
        return count == 2;
    }
}
