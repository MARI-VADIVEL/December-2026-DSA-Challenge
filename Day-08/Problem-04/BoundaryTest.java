import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("stable partition");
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
        int[] a = new int[200], want = new int[200];
        for (int i=0; i<100; i++) {
            a[2*i] = want[100+i] = i;
            a[2*i+1] = want[i] = -100+i;
        }
        expect(s.partition(list(a),0),want);
        expect(s.partition(list(a),-200),a);
        expect(s.partition(list(a),200),a);
    }
}
