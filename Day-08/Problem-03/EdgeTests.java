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
        if (!(s.deleteMiddle(list(1)) == null)) {
            throw new AssertionError("Singleton");
        }
        if (!(same(s.deleteMiddle(list(4,7,8,9)),4,7,9))) {
            throw new AssertionError("Even middle");
        }
        if (!(same(s.deleteMiddle(list(1,2,3)),1,3))) {
            throw new AssertionError("Odd middle");
        }
    }
}
