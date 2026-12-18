/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode swapPairs(ListNode head) {
        // Dummy node acts as the node right before the head
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        // Ensure there are at least two nodes left to swap
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = prev.next.next;

            // Rewire pointers to swap 'first' and 'second'
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Move 'prev' two steps forward for the next pair
            prev = first;
        }

        return dummy.next;
    }
}
