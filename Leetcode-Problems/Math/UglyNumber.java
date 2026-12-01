
/*
 * LeetCode 263: Ugly Number
 * Difficulty: Easy
 *
 * Approach: Repeated Prime Factor Division
 *
 * Idea:
 * An ugly number is a positive number whose
 * prime factors are only 2, 3, and 5.
 *
 * Steps:
 * 1. If n <= 0, return false.
 * 2. Divide n by 2 while it is divisible by 2.
 * 3. Divide n by 3 while it is divisible by 3.
 * 4. Divide n by 5 while it is divisible by 5.
 * 5. If the remaining number is 1, it is ugly.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

class Solution {
    public boolean isUgly(int n) {

        if (n <= 0) {
            return false;
        }

        while (n % 2 == 0) {
            n /= 2;
        }

        while (n % 3 == 0) {
            n /= 3;
        }

        while (n % 5 == 0) {
            n /= 5;
        }

        return n == 1;
    }
}
