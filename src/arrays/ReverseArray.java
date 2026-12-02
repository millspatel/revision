package arrays;

import java.util.Arrays;

// Arrays #6 - reverse an array in place (swap from both ends)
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
