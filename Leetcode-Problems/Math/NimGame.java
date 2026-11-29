class Solution {
    public boolean canWinNim(int n) {

        // If n is divisible by 4, we cannot win
        // Otherwise, we can always make a winning move
        return n % 4 != 0;
    }
}
