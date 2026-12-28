import java.util.*;

class CrossCheck {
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
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int n = 1+r.nextInt(40), l = r.nextInt(n), h = l+r.nextInt(n-l);
            int[] a = r.ints(n,-100,101).toArray(), want = a.clone();
            for (int i=l; i<=h; i++) want[i] = a[l+h-i];
            expect(s.reverseBetween(list(a),l+1,h+1),want);
        }
    }
}
