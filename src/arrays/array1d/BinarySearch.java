package arrays.array1d;

/*
 * Arrays #13 - Binary Search
 * Finds a number in a sorted array and returns its index, or -1 if it is not there.
 *
 * What is binary search?
 * It only works on a sorted array. Instead of checking every element, it looks
 * at the middle one. If that is the key, it is done. If the middle is bigger than
 * the key, the key can only be in the left half, so it throws the right half away
 * (high = mid - 1). If the middle is smaller, it throws the left half away
 * (low = mid + 1). It keeps halving until it finds the key or low passes high.
 *
 * Example, key = 25 in [3, 6, 8, 12, 14, 17, 25, 29, 31, 36, 42, 47, 53, 55, 62]:
 *   low 0, high 14 -> mid 7, nums[7] = 29 > 25 -> search the left half
 *   low 0, high 6  -> mid 3, nums[3] = 12 < 25 -> search the right half
 *   low 4, high 6  -> mid 5, nums[5] = 17 < 25 -> search the right half
 *   low 6, high 6  -> mid 6, nums[6] = 25      -> found at index 6
 *
 * Time: O(log n). 15 elements need at most 4 checks; linear search may need 15.
 *
 * Input : key = 25   ->  Output: the element 25 is at 6
 * Input : key = 30   ->  Output: the element is not found !
 */
public class BinarySearch {
    static void main(String[] args) {
    int [] nums = {3,6,8,12,14,17,25,29,31,36,42,47,53,55,62};
        int key = 25;
        int result = binary(nums,key);
        if (result==-1){
            System.out.println("the element is not found !");
        }
        else {
            System.out.printf("the element %d is at %d ",key,result);
        }
    }

    static int binary(int []nums , int key){
        int low = 0 ;
        int high = nums.length-1;
        while (low <= high){
            int mid = (low + high)/2;
            if (nums[mid]==key){
                return mid;
            }
            else if(nums[mid] > key){
                high = mid - 1 ;
            }
            else {
                low = mid + 1 ;
            }

            }

        return -1;
    }

    }

