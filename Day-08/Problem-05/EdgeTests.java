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
        if (!(same(s.reverseBetween(list(4),1,1),4))) {
            throw new AssertionError("Equal bounds");
        }
        if (!(same(s.reverseBetween(list(1,2,3),1,3),3,2,1))) {
            throw new AssertionError("Whole list");
        }
        if (!(same(s.reverseBetween(list(2,4,6,8,9),2,4),2,8,6,4,9))) {
            throw new AssertionError("Interior");
        }
    }
}
