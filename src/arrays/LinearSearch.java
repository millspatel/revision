package arrays;

import java.util.Arrays;
import java.util.Scanner;

// Arrays #4 - linear search (to finish: return the index, or -1 if not found)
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
