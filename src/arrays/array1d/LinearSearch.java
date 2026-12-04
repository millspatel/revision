package arrays.array1d;

import java.util.Arrays;
import java.util.Scanner;

/*
 * Arrays #4 - Linear Search
 * Checks each element one by one to find a number in the array
 * [1, 5, 56, 34, 12, 34, 57, 78, 90, 22, 5, 7] and prints its index.
 *
 * Input : 34    ->  Output: The Number is at index 3
 * Input : 100   ->  Output: The number is not found
 */
public class LinearSearch {
    public static void main(String[] args) {
        linearSearch();
    }

    static void linearSearch() {
        Scanner in = new Scanner(System.in);
        int[] nums = {1, 5, 56, 34, 12, 34, 57, 78, 90, 22, 5, 7};
        boolean find = false;
        System.out.println(Arrays.toString(nums));
        System.out.print("Enter the number you want : ");
        int searchNum = in.nextInt();

        for (int i = 0; i < nums.length; i++) {
            if (searchNum == nums[i]) {
                System.out.printf("The Number is at index %d%n", i);
                find = true;
                break;
            }
        }
        if (!find) {
            System.out.println("The number is not found");
        }
    }
}
