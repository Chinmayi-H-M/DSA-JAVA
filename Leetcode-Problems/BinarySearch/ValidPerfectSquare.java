
/*
 * LeetCode 367: Valid Perfect Square
 * Difficulty: Easy
 *
 * Approach: Binary Search
 *
 * Idea:
 * Find whether there exists an integer whose square
 * is equal to the given number.
 *
 * Steps:
 * 1. If num < 2, return true.
 * 2. Initialize low = 1 and high = num / 2.
 * 3. Calculate mid and its square.
 * 4. If mid * mid == num, return true.
 * 5. If mid * mid < num, search the right half.
 * 6. Otherwise, search the left half.
 * 7. If no matching square is found, return false.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

class Solution {
    public boolean isPerfectSquare(int num) {

        if (num < 2) {
            return true;
        }

        long low = 1;
        long high = num / 2;

        while (low <= high) {

            long mid = low + (high - low) / 2;
            long square = mid * mid;

            if (square == num) {
                return true;
            }
            else if (square < num) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return false;
    }
}
