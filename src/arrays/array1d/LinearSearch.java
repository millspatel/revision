package arrays.array1d;

import java.util.Arrays;
import java.util.Scanner;

/*
 * Arrays #4 - Linear Search
 * Checks each element one by one to find a number in the array
 * [1, 5, 56, 34, 12, 34, 57, 78, 90, 22, 5, 7].
 * linearSearch() returns the index of the first match, or -1 if it is not there.
 *
 * Input : 34    ->  Output: The Number is at index 3
 * Input : 100   ->  Output: The number is not found
 */
public class LinearSearch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] nums = {1, 5, 56, 34, 12, 34, 57, 78, 90, 22, 5, 7};
        System.out.println(Arrays.toString(nums));
        System.out.print("Enter the number you want : ");
        int searchNum = in.nextInt();

        int index = linearSearch(nums, searchNum);
        if (index == -1) {
            System.out.println("The number is not found");
        } else {
            System.out.printf("The Number is at index %d%n", index);
        }
        in.close();
    }

    // returns the index of the first match, or -1 if key is not in the array
    static int linearSearch(int[] nums, int key) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == key) {
                return i;
            }
        }
        return -1;
    }
}
