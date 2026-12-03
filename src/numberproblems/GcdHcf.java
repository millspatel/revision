package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #13 - GCD / HCF
 * Finds the greatest common divisor of two numbers: the largest number
 * that divides both of them.
 *
 * Input : 12 and 18
 * Output: GCD of 12 and 18 is 6
 */
public class GcdHcf {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the first number : ");
        int number1 = in.nextInt();
        System.out.printf("Enter the second number : ");
        int number2 = in.nextInt();
        if (number1 == 0 && number2 == 0) {
            System.out.printf("GCD of 0 and 0 is not defined ");
        } else {
            System.out.printf("GCD of %d and %d is %d ", number1, number2, findGcd(number1, number2));
        }
        in.close();
    }

    static int findGcd(int number1, int number2) {
        number1 = Math.abs(number1);
        number2 = Math.abs(number2);

        if (number1 == 0) {
            return number2;
        }
        if (number2 == 0) {
            return number1;
        }

        int smaller = Math.min(number1, number2);
        int highestDivisor = 1;
        for (int i = 1; i <= smaller; i++) {
            if (number1 % i == 0 && number2 % i == 0) {
                highestDivisor = i;
            }
        }
        return highestDivisor;
    }
}
