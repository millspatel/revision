package arrays.array1d;

/*
 * Arrays #7 (first try) - Second Largest Using Sort
 * Sorts the array in ascending order, then takes the second-to-last element.
 * Note: gives the wrong answer when the largest number appears twice,
 * e.g. [10, 5, 20, 20, 8] gives 20 instead of 10. See SecondLargest for the fix.
 *
 * Input : [8, 7, 4, 2, 3]   (set in the code)
 * Output: the second largest number is 7
 */
public class SecondLargestUsingSort {
    public static void main(String[] args) {
        secondLargestNumber(sortingNumber());
    }

    static int[] sortingNumber() {
        int[] nums = {8, 7, 4, 2, 3};
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[i]) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        return nums;
    }

    static void secondLargestNumber(int[] nums) {
        System.out.println("the second largest number is " + nums[nums.length - 2]);
    }
}
