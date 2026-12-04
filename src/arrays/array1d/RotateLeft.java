package arrays.array1d;

import java.util.Arrays;

/*
 * Arrays #9 - Rotate Left by k
 * Rotates the array k places to the left, in place, using three reverses.
 *
 * Input : [1, 2, 3, 4, 5], k = 2   (set in the code)
 * Output: [3, 4, 5, 1, 2]
 */
public class RotateLeft {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        int k = 2;

        System.out.println("Before : " + Arrays.toString(nums));
        rotateLeft(nums, k);
        System.out.println("After  : " + Arrays.toString(nums));
    }

    // Rotates nums to the left by k places, in place, using three reverses
    static void rotateLeft(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) {
            return;
        }
        k = k % n;   // rotating by n brings the array back, so 7 on 5 elements = 2

        reverse(nums, 0, n - 1);      // whole array      -> [5, 4, 3, 2, 1]
        reverse(nums, 0, n - k - 1);  // first n - k part -> [3, 4, 5, 2, 1]
        reverse(nums, n - k, n - 1);  // last k part      -> [3, 4, 5, 1, 2]
    }

    // Reverses nums between index start and index end (both included)
    static void reverse(int[] nums, int start, int end) {
        int temp;
        for (int i = end, j = start; i > j; i--, j++) {
            temp = nums[j];
            nums[j] = nums[i];
            nums[i] = temp;
        }
    }
}
