import java.util.*;

class CrossCheck {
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
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int n = 1+r.nextInt(80), k = 1+r.nextInt(n);
            int[] a = r.ints(n,0,101).toArray(), want = a.clone();
            want[k-1] = a[n-k];
            want[n-k] = a[k-1];
            expect(s.swapNodes(list(a),k),want);
        }
    }
}
