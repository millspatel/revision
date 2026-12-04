package arrays.array1d;

import java.util.Arrays;
import java.util.Scanner;

/*
 * Arrays #2 - Sum & Average
 * Reads an array from the keyboard and prints the sum and the average.
 *
 * Input : size 4, numbers 2 4 6 8
 * Output: Sum = 20, average = 5.00
 */
public class SumAndAverage {
    public static void main(String[] args) {
        sumAndAverage();
    }

    static void sumAndAverage() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int size = in.nextInt();
        if (size <= 0) {
            System.out.println("Size must be greater than 0");
            return;
        }

        int[] nums = new int[size];

        System.out.println("Enter the Array");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = in.nextInt();
        }

        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }
        double avg = (double) sum / nums.length;

        System.out.printf("The Sum of the %s is %d%n", Arrays.toString(nums), sum);
        System.out.printf("The average of the %s is %.2f%n", Arrays.toString(nums), avg);
    }
}
