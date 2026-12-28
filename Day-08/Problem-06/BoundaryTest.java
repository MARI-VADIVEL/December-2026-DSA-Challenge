import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("symmetric node swaps");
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
        int[] a = new int[100000];
        a[0] = 1;
        a[99999] = 100;
        ListNode head = s.swapNodes(list(a),100000);
        check(head.val == 100);
        expect(s.swapNodes(head,1),a);
        expect(s.swapNodes(list(1,2,3),2),new int[]{1,2,3});
    }
}
