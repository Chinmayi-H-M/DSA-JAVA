
/*
 * LeetCode 303: Range Sum Query - Immutable
 * Difficulty: Easy
 *
 * Approach: Prefix Sum
 *
 * Idea:
 * prefix[i] stores the sum of all elements
 * from index 0 to index i.
 *
 * To calculate sum from left to right:
 * prefix[right] - prefix[left - 1]
 *
 * If left == 0, return prefix[right].
 *
 * Time Complexity:
 * Constructor: O(n)
 * sumRange(): O(1)
 *
 * Space Complexity: O(n)
 */

class NumArray {

    int[] prefix;

    // Builds the prefix sum array
    public NumArray(int[] nums) {

        prefix = new int[nums.length];

        prefix[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
    }

    // Returns the sum between left and right (inclusive)
    public int sumRange(int left, int right) {

        if (left == 0) {
            return prefix[right];
        }

        return prefix[right] - prefix[left - 1];
    }
}
