package Practice;

/**
 * LeetCode 72: Edit Distance
 * Difficulty: Medium
 * 
 * Given two strings word1 and word2, return the minimum number of operations 
 * required to convert word1 to word2.
 * 
 * You have the following three operations permitted on a word:
 * - Insert a character
 * - Delete a character
 * - Replace a character
 * 
 * Approach:
 * - Space-Optimized Dynamic Programming (1D Rolling Array).
 * - Let dp[j] represent the minimum edit distance between the current prefix of word1 
 *   (length i) and prefix word2[0..j-1] (length j).
 * - Ensure word2 is the shorter string to minimize auxiliary space to O(min(m, n)).
 * - Transition for each (i, j):
 *   - If word1[i - 1] == word2[j - 1]: no operation needed -> dp[j] = prevDiagonal (dp[i-1][j-1]).
 *   - Else: 1 + min(
 *       prevDiagonal,  // Replace word1[i - 1] with word2[j - 1]
 *       dp[j],         // Delete word1[i - 1]
 *       dp[j - 1]      // Insert word2[j - 1]
 *     )
 * 
 * Complexity:
 * - Time: O(m * n), where m = word1.length() and n = word2.length().
 * - Space: O(min(m, n)), using a single 1D DP array over the shorter string.
 */
public class EditDistance {

    public int minDistance(String word1, String word2) {
        if (word1 == null) {
            word1 = "";
        }
        if (word2 == null) {
            word2 = "";
        }

        // Keep word2 as the shorter string so DP array uses O(min(m, n)) space
        if (word1.length() < word2.length()) {
            String temp = word1;
            word1 = word2;
            word2 = temp;
        }

        int m = word1.length();
        int n = word2.length();
        int[] dp = new int[n + 1];

        // Base case: converting empty word1 to word2[0..j-1] requires j insertions
        for (int j = 0; j <= n; j++) {
            dp[j] = j;
        }

        for (int i = 1; i <= m; i++) {
            int prevDiagonal = dp[0];
            dp[0] = i; // Converting word1[0..i-1] to empty word2 requires i deletions

            for (int j = 1; j <= n; j++) {
                int temp = dp[j];

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = prevDiagonal;
                } else {
                    dp[j] = 1 + Math.min(prevDiagonal, Math.min(dp[j], dp[j - 1]));
                }

                prevDiagonal = temp;
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        EditDistance solution = new EditDistance();

        // Test 1: "horse" -> "ros"
        // horse -> rorse -> rose -> ros (3 operations)
        System.out.println("Test 1 (\"horse\", \"ros\"): " + solution.minDistance("horse", "ros"));
        // Expected: 3

        // Test 2: "intention" -> "execution"
        // intention -> inention -> enention -> exention -> exection -> execution (5 operations)
        System.out.println("Test 2 (\"intention\", \"execution\"): " + solution.minDistance("intention", "execution"));
        // Expected: 5

        // Test 3: Empty string edge cases
        System.out.println("Test 3 (\"\", \"abc\"): " + solution.minDistance("", "abc"));
        // Expected: 3
        System.out.println("Test 4 (\"\", \"\"): " + solution.minDistance("", ""));
        // Expected: 0

        // Test 5: Identical strings
        System.out.println("Test 5 (\"algorithm\", \"algorithm\"): " + solution.minDistance("algorithm", "algorithm"));
        // Expected: 0
    }
}
