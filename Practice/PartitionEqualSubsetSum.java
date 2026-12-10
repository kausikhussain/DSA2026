package Practice;

/**
 * LeetCode 416: Partition Equal Subset Sum
 * Difficulty: Medium
 * 
 * Given an integer array nums, return true if you can partition the array into two 
 * subsets such that the sum of the elements in both subsets is equal, or false otherwise.
 * 
 * Approach:
 * - 0/1 Knapsack Dynamic Programming (Space-Optimized 1D Boolean Array).
 * - If the total sum is odd, it is impossible to split the array into two equal integer sums.
 * - Otherwise, target = totalSum / 2. The problem reduces to finding whether any subset sums to target.
 * - Maintain dp[s] = true if subset sum s can be formed from processed elements.
 * - Iterate backwards from target down to num for each number so every element is used at most once.
 * - Exit early as soon as dp[target] becomes true.
 * 
 * Complexity:
 * - Time: O(n * target), where n is nums.length and target = sum(nums) / 2.
 * - Space: O(target) auxiliary memory for the 1D DP array.
 */
public class PartitionEqualSubsetSum {

    public boolean canPartition(int[] nums) {
        if (nums == null || nums.length < 2) {
            return false;
        }

        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        // An odd total sum cannot be partitioned into two equal subsets
        if (totalSum % 2 != 0) {
            return false;
        }

        int target = totalSum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            // Traverse backwards to ensure each element is chosen at most once (0/1 knapsack)
            for (int sum = target; sum >= num; sum--) {
                if (dp[sum - num]) {
                    dp[sum] = true;
                }
            }

            if (dp[target]) {
                return true;
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {
        PartitionEqualSubsetSum solution = new PartitionEqualSubsetSum();

        // Test 1: [1, 5, 11, 5] -> [1, 5, 5] and [11]
        int[] nums1 = {1, 5, 11, 5};
        System.out.println("Test 1 [1, 5, 11, 5]: " + solution.canPartition(nums1)); // Expected: true

        // Test 2: [1, 2, 3, 5] -> Odd sum (11)
        int[] nums2 = {1, 2, 3, 5};
        System.out.println("Test 2 [1, 2, 3, 5]: " + solution.canPartition(nums2)); // Expected: false

        // Test 3: [1, 2, 5] -> Even sum (8), no subset sums to 4
        int[] nums3 = {1, 2, 5};
        System.out.println("Test 3 [1, 2, 5]: " + solution.canPartition(nums3)); // Expected: false

        // Test 4: [2, 2, 1, 1] -> [2, 1] and [2, 1]
        int[] nums4 = {2, 2, 1, 1};
        System.out.println("Test 4 [2, 2, 1, 1]: " + solution.canPartition(nums4)); // Expected: true

        // Test 5: Single element [2]
        int[] nums5 = {2};
        System.out.println("Test 5 [2]: " + solution.canPartition(nums5)); // Expected: false
    }
}
