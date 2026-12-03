
/*
 * LeetCode 306: Additive Number
 * Difficulty: Medium
 *
 * Approach: Try All Possible First Two Numbers + Greedy Matching
 *
 * Idea:
 * An additive sequence is a sequence where every number
 * after the first two is the sum of the previous two.
 *
 * Steps:
 * 1. Try every possible length for the first number.
 * 2. Try every possible length for the second number.
 * 3. Reject numbers with leading zeros.
 * 4. Calculate the sum of the previous two numbers.
 * 5. Check whether the remaining string starts with that sum.
 * 6. Update the previous two numbers and continue.
 * 7. Return true if the entire string is consumed
 *    and at least three numbers are found.
 *
 * Time Complexity: O(n^3) approximately
 * Space Complexity: O(n) for substring and sum strings.
 */

class Solution {
    public boolean isAdditiveNumber(String num) {

        int n = num.length();

        // Try all possible first number lengths
        for (int i = 1; i <= n / 2; i++) {

            String first = num.substring(0, i);

            // First number cannot have leading zeros
            if (first.length() > 1 && first.charAt(0) == '0') {
                break;
            }

            // Try all possible second number lengths
            for (int j = 1; Math.max(i, j) <= n - i - j; j++) {

                String second = num.substring(i, i + j);

                // Second number cannot have leading zeros
                if (second.length() > 1 && second.charAt(0) == '0') {
                    break;
                }

                long a = Long.parseLong(first);
                long b = Long.parseLong(second);

                int index = i + j;
                int count = 2;

                // Check the remaining sequence
                while (index < n) {

                    long sum = a + b;
                    String sumStr = String.valueOf(sum);

                    // Expected sum must match the remaining string
                    if (!num.startsWith(sumStr, index)) {
                        break;
                    }

                    // Move forward by the matched sum's length
                    index += sumStr.length();

                    // Update previous two numbers
                    a = b;
                    b = sum;

                    count++;
                }

                // Entire string must be consumed
                // and at least three numbers must exist
                if (index == n && count >= 3) {
                    return true;
                }
            }
        }

        return false;
    }
}
