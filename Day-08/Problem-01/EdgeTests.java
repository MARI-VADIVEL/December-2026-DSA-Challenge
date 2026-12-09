class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this(val, null);
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class EdgeTests {
    static ListNode list(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
        }
        return head;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.getDecimalValue(list(0)) == 0)) {
            throw new AssertionError("Single zero");
        }
        if (!(s.getDecimalValue(list(0,1,0)) == 2)) {
            throw new AssertionError("Leading zero");
        }
        if (!(s.getDecimalValue(list(1,1,0,1)) == 13)) {
            throw new AssertionError("Four bits");
        }
    }
}
