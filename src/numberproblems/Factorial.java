package numberproblems;

import java.util.Scanner;

// Today's Challenge #3 - Factorial (recursive)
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
