package arrays.array1d;

import java.util.Arrays;
import java.util.Scanner;

/*
 * Arrays #3 - Max & Min
 * Reads an array from the keyboard and finds the largest and smallest
 * number in a single loop.
 *
 * Input : size 4, numbers 5 1 9 3
 * Output: Maximum = 9, Minimum = 1
 */
public class MaxAndMin {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int size = in.nextInt();
        if (size <= 0) {
            System.out.println("Size must be greater than 0");
            in.close();
            return;
        }

        int[] nums = new int[size];

        System.out.println("Enter the Array");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = in.nextInt();
        }

        int[] result = maxAndMin(nums);

        System.out.printf("The Maximum number out of the %s is %d%n", Arrays.toString(nums), result[0]);
        System.out.printf("The Minimum number out of the %s is %d%n", Arrays.toString(nums), result[1]);
        in.close();
    }

    // finds both in one loop and returns them as {max, min}
    static int[] maxAndMin(int[] nums) {
        int max = nums[0];
        int min = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        return new int[]{max, min};
    }
}
