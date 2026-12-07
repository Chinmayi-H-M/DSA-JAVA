
import java.util.Arrays;

/*
 * LeetCode 204: Count Primes
 * Difficulty: Medium
 *
 * Approach: Sieve of Eratosthenes
 *
 * Idea:
 * Find all prime numbers smaller than n.
 *
 * Steps:
 * 1. Create a boolean array isPrime of size n.
 * 2. Initially mark all numbers as prime.
 * 3. Mark 0 and 1 as not prime.
 * 4. Start checking from 2.
 * 5. If a number is prime, mark all its multiples
 *    starting from i * i as not prime.
 * 6. Count all remaining prime numbers.
 *
 * Time Complexity: O(n log log n)
 * Space Complexity: O(n)
 */

class Solution {
    public int countPrimes(int n) {

        if (n < 2) {
            return 0;
        }

        boolean[] isPrime = new boolean[n];

        // Initially assume every number is prime
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = false;

        // Eliminate multiples of prime numbers
        for (int i = 2; i * i < n; i++) {

            if (isPrime[i]) {

                // Start from i * i because smaller
                // multiples are already eliminated
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Count remaining prime numbers
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (isPrime[i]) {
                count++;
            }
        }

        return count;
    }
}
