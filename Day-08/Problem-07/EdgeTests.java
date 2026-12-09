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
    static boolean same(ListNode node, int... expected) {
        for (int value : expected) {
            if (node == null || node.val != value) {
                return false;
            }
            node = node.next;
        }
        return node == null;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.mergeKLists(new ListNode[0]) == null)) {
            throw new AssertionError("No lists");
        }
        if (!(s.mergeKLists(new ListNode[]{null,null}) == null)) {
            throw new AssertionError("All empty");
        }
        if (!(same(s.mergeKLists(new ListNode[]{list(1,5),list(2,3),null,list(2,8)}),1,2,2,3,5,8))) {
            throw new AssertionError("Duplicates across lists");
        }
        if (!(same(s.mergeKLists(new ListNode[]{list(-3,2),list(-1)}),-3,-1,2))) {
            throw new AssertionError("Negative values");
        }
    }
}
