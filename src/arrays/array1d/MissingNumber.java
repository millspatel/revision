package arrays.array1d;

import java.util.Arrays;

/*
 * Arrays #11 - Missing Number from 1 to n
 * The array holds the numbers 1 to n with one number missing.
 * Missing number = (sum of 1..n) - (sum of the array), where n = length + 1.
 *
 * Input : [1, 2, 4, 5]   (set in the code)
 * Output: the missing number in [1, 2, 4, 5] is 3
 */
public class MissingNumber {
    static int findMissing(int[] nums) {
        int sum = 0 ;
        for (int i = 0 ; i< nums.length ; i++){
            sum = sum+ nums[i];
        }
        int expectedSum = ((nums.length+1)* (nums.length+2))/2;
        return expectedSum - sum;
    }

    static void main(String[] args) {
        int [] nums = {1,2,4,5};
        int missingNumber = findMissing(nums);
        System.out.println( "the missing number in "+ Arrays.toString(nums)+" is "+ missingNumber);

    }
}
