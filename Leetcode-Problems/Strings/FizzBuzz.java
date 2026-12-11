
import java.util.ArrayList;
import java.util.List;

/*
 * LeetCode 412: Fizz Buzz
 * Difficulty: Easy
 *
 * Approach: Conditional Statements / Modulo Operator
 *
 * Idea:
 * Generate strings from 1 to n based on divisibility.
 *
 * Rules:
 * 1. Divisible by both 3 and 5 -> "FizzBuzz"
 * 2. Divisible by 3 -> "Fizz"
 * 3. Divisible by 5 -> "Buzz"
 * 4. Otherwise -> Convert the number to a string.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n) for the output list.
 */

class Solution {
    public List<String> fizzBuzz(int n) {

        ArrayList<String> res = new ArrayList<>();

        for (int i = 1; i <= n; i++) {

            if (i % 3 == 0 && i % 5 == 0) {
                res.add("FizzBuzz");
            }
            else if (i % 3 == 0 && i % 5 != 0) {
                res.add("Fizz");
            }
            else if (i % 5 == 0 && i % 3 != 0) {
                res.add("Buzz");
            }
            else {
                res.add(Integer.toString(i));
            }
        }

        return res;
    }
}
