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
        if (!(same(s.swapNodes(list(1,2,3),2),1,2,3))) {
            throw new AssertionError("Middle stays fixed");
        }
        if (!(same(s.swapNodes(list(1,2,3),3),3,2,1))) {
            throw new AssertionError("Opposite ends");
        }
        if (!(same(s.swapNodes(list(1,3,5,7,9),2),1,7,5,3,9))) {
            throw new AssertionError("Interior");
        }
    }
}
