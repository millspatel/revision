package arrays.array1d;

/*
 * Arrays #8 - Frequency of Each Element
 * Prints how many times each number appears in an array.
 * A visited[] array makes sure each number is counted only once.
 *
 * Input : [1, 2, 2, 3, 1]   (set in the code)
 * Output: the frequency of 1 is 2
 *         the frequency of 2 is 2
 *         the frequency of 3 is 1
 */
public class FrequencyCount {
    public static void main(String[] args) {
        frequencyCount();
    }

    static void frequencyCount() {
        int[] nums = {1, 2, 2, 3, 1};
        boolean[] visited = new boolean[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (visited[i]) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println("the frequency of " + nums[i] + " is " + count);
        }
    }
}
