package arrays.array1d;

import java.util.Arrays;

/*
 * Arrays #6 - Reverse an Array in Place
 * Reverses the array by swapping elements from both ends, with no second array.
 *
 * Input : [1, 2, 3, 4, 5]   (set in the code)
 * Output: [5, 4, 3, 2, 1]
 */
public class ReverseArray {
    public static void main(String[] args) {

         int [] nums = reverseArray();
        System.out.println(Arrays.toString(nums));
    }

    static int[]  reverseArray() {
        int[] nums = {1, 2, 3, 4, 5};
        int temp;
        for (int i = nums.length - 1, j = 0; i > j; i--, j++) {
            temp = nums[j];
            nums[j] = nums[i];
            nums[i] = temp;
        }
         return nums;
    }
}
