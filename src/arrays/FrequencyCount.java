package arrays;

// Arrays #8 - frequency of each element (visited array to skip duplicates)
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
