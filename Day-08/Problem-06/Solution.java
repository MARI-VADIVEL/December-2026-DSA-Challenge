class Solution {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode front = head;
        for (int position = 1; position < k; position++) {
            front = front.next;
        }
        ListNode back = head;
        for (ListNode runner = front; runner.next != null; runner = runner.next) {
            back = back.next;
        }
        int value = front.val;
        front.val = back.val;
        back.val = value;
        return head;
    }
}
