package arrays;

import java.util.Arrays;

// Arrays #6 - reverse an array in place (swap from both ends)
public class ReverseArray {
    public static void main(String[] args) {
        reverseArray();
    }

    static void reverseArray() {
        int[] nums = {1, 2, 3, 4, 5};
        int temp;
        for (int i = nums.length - 1, j = 0; i > j; i--, j++) {
            temp = nums[j];
            nums[j] = nums[i];
            nums[i] = temp;
        }
        System.out.println(Arrays.toString(nums));
    }
}
