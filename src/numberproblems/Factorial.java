package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #3 - Factorial (recursive)
 * Finds n! = n x (n-1) x ... x 1 using recursion.
 * Negative numbers are rejected.
 *
 * Input : 5
 * Output: the factorial of 5 is 120
 */
public class Factorial {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number :");
        int number = in.nextInt();
        if (number < 0) {
            System.out.printf("factorial is not defined for negative numbers ");
        } else {
            long factorial = factorialNumber(number);
            System.out.printf("the factorial of %d is %d ", number, factorial);
        }
        in.close();
    }

    static long factorialNumber(int number) {
        if (number <= 1) {
            return 1;
        }
        return number * factorialNumber(number - 1);
    }
}
