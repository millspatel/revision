package arrays;

import java.util.Arrays;
import java.util.Scanner;

// Arrays #3 - find max and min in a single loop
public class MaxAndMin {
    public static void main(String[] args) {
        maxAndMin();
    }

    static void maxAndMin() {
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

        System.out.printf("The Maximum number out of the %s is %d%n", Arrays.toString(nums), max);
        System.out.printf("The Minimum number out of the %s is %d%n", Arrays.toString(nums), min);
    }
}
