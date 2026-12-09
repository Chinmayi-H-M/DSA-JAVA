
/*
 * LeetCode 83: Remove Duplicates from Sorted List
 * Difficulty: Easy
 *
 * Approach: Two Pointers (Iterative)
 *
 * Idea:
 * Since the linked list is sorted, duplicate values
 * will always appear next to each other.
 *
 * Steps:
 * 1. Start with curr pointing to the head.
 * 2. Compare curr.val with curr.next.val.
 * 3. If both values are equal:
 *      Skip the duplicate node.
 * 4. Otherwise:
 *      Move curr to the next node.
 * 5. Continue until the end of the list.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        // Handle an empty linked list
        if (head == null) {
            return null;
        }

        ListNode curr = head;

        // Traverse the linked list
        while (curr != null && curr.next != null) {

            if (curr.val == curr.next.val) {

                // Skip the duplicate node
                curr.next = curr.next.next;

            } else {

                // Move to the next node
                curr = curr.next;
            }
        }

        return head;
    }
}
