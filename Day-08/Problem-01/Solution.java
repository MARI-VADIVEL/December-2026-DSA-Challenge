class Solution {
    public int getDecimalValue(ListNode head) {
        int value = 0;
        for (ListNode node = head; node != null; node = node.next) {
            value = 2 * value + node.val;
        }
        return value;
    }
}
