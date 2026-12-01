package arrays;

import java.util.Scanner;

// Arrays #1 - read n numbers into an array and print them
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
