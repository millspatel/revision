package arrays.array1d;

import java.util.Arrays;

/*
 * Arrays #5 - Count Even, Odd and Negative
 * Counts how many even, odd and negative numbers are in an array.
 *
 * Input : [1, 2, 5, 3, 21, 3, -2, -6, -8]   (set in the code)
 * Output: even = 4, odd = 5, negative = 3
 */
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
