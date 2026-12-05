
/*
 * LeetCode 72: Edit Distance
 * Difficulty: Medium
 *
 * Approach: Dynamic Programming (2D DP)
 *
 * Idea:
 * Find the minimum number of operations required
 * to convert word1 into word2.
 *
 * Allowed operations:
 * 1. Insert a character
 * 2. Delete a character
 * 3. Replace a character
 *
 * DP Definition:
 * dp[i][j] = Minimum operations required to convert
 *            first i characters of word1 into
 *            first j characters of word2.
 *
 * Base Cases:
 * dp[i][0] = i  (Delete all characters)
 * dp[0][j] = j  (Insert all characters)
 *
 * Transition:
 * If characters match:
 * dp[i][j] = dp[i-1][j-1]
 *
 * Otherwise:
 * dp[i][j] = 1 + min(
 *     dp[i-1][j],   // Delete
 *     dp[i][j-1],   // Insert
 *     dp[i-1][j-1]  // Replace
 * )
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

class Solution {
    public int minDistance(String word1, String word2) {

        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m + 1][n + 1];

        // Base case: Convert word1 to an empty string
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        // Base case: Convert an empty string to word2
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        // Fill the DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {

                    // Characters match: No operation needed
                    dp[i][j] = dp[i - 1][j - 1];

                } else {

                    // Choose the minimum among delete, insert, replace
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j],
                        Math.min(dp[i][j - 1], dp[i - 1][j - 1])
                    );
                }
            }
        }

        return dp[m][n];
    }
}
