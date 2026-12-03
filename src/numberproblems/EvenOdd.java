package numberproblems;

import java.util.Scanner;

/*
 * Today's Challenge #1 - Even or Odd
 * Checks whether a number is even or odd using % 2.
 *
 * Input : 7
 * Output: 7 is an odd number
 */
public class EvenOdd {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter the number : ");
        int number = in.nextInt();
        oddEven(number);
        in.close();
    }

    static void oddEven(int number) {
        if (number % 2 == 0) {
            System.out.printf("%d is an even number \n", number);
        } else {
            System.out.printf("%d is an odd number \n", number);
        }
    }
}
