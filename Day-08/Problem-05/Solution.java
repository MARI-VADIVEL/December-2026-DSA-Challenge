class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        for (int index = 1; index < left; index++) {
            before = before.next;
        }
        ListNode tail = before.next;
        for (int move = left; move < right; move++) {
            ListNode node = tail.next;
            tail.next = node.next;
            node.next = before.next;
            before.next = node;
        }
        return dummy.next;
    }
}
