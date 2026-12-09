class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode low = new ListNode(0);
        ListNode high = new ListNode(0);
        ListNode lowTail = low;
        ListNode highTail = high;
        while (head != null) {
            ListNode next = head.next;
            head.next = null;
            if (head.val < x) {
                lowTail.next = head;
                lowTail = head;
            } else {
                highTail.next = head;
                highTail = head;
            }
            head = next;
        }
        lowTail.next = high.next;
        return low.next;
    }
}
