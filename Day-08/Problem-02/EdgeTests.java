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
    static ListNode prefix(int value, ListNode next) {
        return new ListNode(value, next);
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        ListNode shared = list(7, 9);
        if (!(s.getIntersectionNode(list(2), list(2)) == null)) {
            throw new AssertionError("Equal values, distinct nodes");
        }
        if (!(s.getIntersectionNode(shared, shared) == shared)) {
            throw new AssertionError("Shared head");
        }
        if (!(s.getIntersectionNode(prefix(4,shared), prefix(2,prefix(3,shared))) == shared)) {
            throw new AssertionError("Unequal prefixes");
        }
    }
}
