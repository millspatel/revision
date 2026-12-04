package arrays.array1d;

import java.util.Arrays;

/*
 * Arrays #10 - Move Zeros to End
 * Moves every 0 to the end of the array in one pass using two pointers,
 * keeping the other numbers in their original order.
 *
 * Input : [0, 1, 0, 12, 3, 0]   (set in the code)
 * Output: [1, 12, 3, 0, 0, 0]
 */
public class MoveZeros {
    static void main(String[] args) {
        int [] nums = {0,1,0,12,3,0};
        System.out.print("array before moving zeros : ");
        System.out.println(Arrays.toString(nums));
        int size = nums.length;
         if(size==0 || size==1){
             return;
         }
         int nz = 0 ;
         int z = 0 ;

         while (nz < size){
             if (nums[nz]!=0){
                 int temp = nums[nz];
                 nums[nz] = nums[z];
                 nums[z] = temp;
                 nz++;
                 z++;
             }
             else {
                 nz++;
             }
         }
        System.out.print("array after  moving zeros : ");

        System.out.println(Arrays.toString(nums));
    }
}
