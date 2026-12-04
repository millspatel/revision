package arrays.array1d;

/*
 * Arrays #7 - Second Largest
 * Finds the largest and second largest number in a single loop.
 * Handles duplicates: if every number is the same, there is no second largest.
 *
 * Input : [25, 10, 38, 10, 35, 48, 20, 50]   (set in the code)
 * Output: largest = 50, second largest = 48
 */
public class SecondLargest {
    public static void main(String[] args) {
        secondLargestNumber();
    }

    static void secondLargestNumber() {
        int[] nums = {25, 10, 38, 10, 35, 48, 20, 50};
        if (nums.length < 2) {
            System.out.println("Need at least 2 numbers");
            return;
        }

        int max1;
        int max2;
        if (nums[0] > nums[1]) {
            max1 = nums[0];
            max2 = nums[1];
        } else if (nums[0] < nums[1]) {
            max1 = nums[1];
            max2 = nums[0];
        } else {
            // first two are equal: no second largest found yet
            max1 = nums[0];
            max2 = Integer.MIN_VALUE;
        }

        for (int i = 2; i < nums.length; i++) {
            if (nums[i] > max1) {
                max2 = max1;
                max1 = nums[i];
            } else if (nums[i] < max1 && nums[i] > max2) {
                max2 = nums[i];
            }
        }

        System.out.printf("The largest number is %d%n", max1);
        if (max2 == Integer.MIN_VALUE) {
            System.out.println("There is no second largest number");
        } else {
            System.out.printf("The second largest number is %d%n", max2);
        }
    }
}
