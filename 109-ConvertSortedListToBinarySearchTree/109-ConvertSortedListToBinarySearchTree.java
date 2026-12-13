// Last updated: 12/13/2026, 9:33:09 AM
class Solution {
    public TreeNode sortedListToBST(ListNode head) {
        if (head == null) return null;
        if (head.next == null) return new TreeNode(head.val); // ✅ base case restored

        // ✅ call middle ONLY ONCE
        ListNode mid = middle(head);

        TreeNode root = new TreeNode(mid.val);

        root.left = sortedListToBST(head);
        root.right = sortedListToBST(mid.next);

        return root;
    }

    public ListNode middle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        // ✅ safe condition
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // ✅ cut the list
        if (prev != null) prev.next = null;

        return slow;
    }
}
