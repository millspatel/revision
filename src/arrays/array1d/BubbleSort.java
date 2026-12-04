package arrays.array1d;

import java.util.Arrays;

/*
 * Arrays #12 - Bubble Sort
 * Sorts an array in ascending order without using Arrays.sort.
 *
 * What is bubble sort?
 * It walks through the array comparing each pair of neighbours and swaps them
 * if they are in the wrong order. After each pass the largest remaining number
 * "bubbles up" to the end, so the next pass can stop one place earlier.
 * If a whole pass makes no swaps, the array is already sorted and it stops early.
 *
 * Example, first pass on [8, 5, 7, 3, 2]:
 *   [5, 8, 7, 3, 2] -> [5, 7, 8, 3, 2] -> [5, 7, 3, 8, 2] -> [5, 7, 3, 2, 8]
 *   8 is now in its final place.
 *
 * Time: O(n^2) in the worst case, O(n) if the array is already sorted.
 *
 * Input : [8, 5, 7, 3, 2]   (set in the code)
 * Output: [2, 3, 5, 7, 8]
 */
public class BubbleSort {
    static void main(String[] args) {

        int [] nums = { 8,5,7,3,2};
        int n = nums.length;
        System.out.println("the array before bubble sort is "+ Arrays.toString(nums));
        System.out.println("the array after buble sort is "+ Arrays.toString(bubbleSort(nums,n)));

    }
    static int [] bubbleSort(int [] nums , int n  ){
        for (int i = 0 ; i< n-1 ; i++){
            int flag = 0 ;
            for (int j = 0 ; j<n-1-i ; j++){
                if (nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;

                    flag = 1 ;
                }
            }
            if (flag==0){
                break;
            }

        }
        return nums;
    }

}
