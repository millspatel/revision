package arrays.array1d;

import java.util.Scanner;

/*
 * Arrays #1 - Input & Print
 * Reads the size of an array and its numbers from the keyboard, then prints them.
 *
 * Input : size 3, numbers 3 8 1
 * Output: 3 8 1
 */
public class InputAndPrint {
    public static void main(String[] args) {
        printNumber();
    }

    static void printNumber() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int size = in.nextInt();
        int[] nums = new int[size];

        System.out.println("Enter the Array !");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = in.nextInt();
        }

        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}
