package arrays;

import java.util.Arrays;

// Arrays #5 - count even, odd and negative numbers
public class CountEvenOddNegative {
    public static void main(String[] args) {
        oddEvenNeg();
    }

    static void oddEvenNeg() {
        int[] nums = {1, 2, 5, 3, 21, 3, -2, -6, -8};
        int noofeven = 0;
        int noofodd = 0;
        int noofneg = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                noofeven++;
            } else {
                noofodd++;
            }

            if (nums[i] < 0) {
                noofneg++;
            }
        }

        System.out.printf("The total number of even numbers in %s is %d%n", Arrays.toString(nums), noofeven);
        System.out.printf("The total number of odd numbers in %s is %d%n", Arrays.toString(nums), noofodd);
        System.out.printf("The total number of negative numbers in %s is %d%n", Arrays.toString(nums), noofneg);
    }
}
