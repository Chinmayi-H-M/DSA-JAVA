
/*
 * LeetCode 200: Number of Islands
 * Difficulty: Medium
 *
 * Approach: DFS (Depth-First Search)
 *
 * Idea:
 * Each group of connected '1's represents one island.
 *
 * Steps:
 * 1. Traverse every cell in the grid.
 * 2. If the current cell contains '1':
 *      - Increment the island count.
 *      - Start DFS from that cell.
 * 3. Mark every visited land cell as '0'.
 * 4. Explore all four directions:
 *      - Down
 *      - Up
 *      - Left
 *      - Right
 * 5. Continue until all cells are visited.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n) in the worst case
 *                   due to recursive DFS stack.
 */

class Solution {

    int m, n;

    public int numIslands(char[][] grid) {

        m = grid.length;
        n = grid[0].length;

        int count = 0;

        // Traverse every cell in the grid
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == '1') {

                    // Found a new island
                    count++;

                    // Visit and sink all connected land cells
                    sink(grid, i, j);
                }
            }
        }

        return count;
    }

    // DFS to mark all connected land cells as water
    private void sink(char[][] grid, int r, int c) {

        // Boundary check
        if (r < 0 || r >= m || c < 0 || c >= n) {
            return;
        }

        // Stop if the cell is already water or visited
        if (grid[r][c] != '1') {
            return;
        }

        // Mark current land cell as visited
        grid[r][c] = '0';

        // Explore all four directions
        sink(grid, r + 1, c); // Down
        sink(grid, r - 1, c); // Up
        sink(grid, r, c - 1); // Left
        sink(grid, r, c + 1); // Right
    }
}
