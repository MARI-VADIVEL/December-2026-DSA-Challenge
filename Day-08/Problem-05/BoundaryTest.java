import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("sublist reversal");
    }

    static ListNode list(int... values) {
        ListNode head = null;
        for (int i=values.length-1; i>=0; i--) head = new ListNode(values[i],head);
        return head;
    }
    static void expect(ListNode p, int[] values) {
        for (int x : values) {
            check(p != null && p.val == x);
            p = p.next;
        }
        check(p == null);
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a = new int[500];
        for (int i=0; i<500; i++) a[i] = i%101;
        ListNode head = list(a);
        ListNode reversed = s.reverseBetween(head,1,500);
        check(head.next == null);
        expect(s.reverseBetween(reversed,1,500),a);
        expect(s.reverseBetween(list(a),500,500),a);
    }
}
