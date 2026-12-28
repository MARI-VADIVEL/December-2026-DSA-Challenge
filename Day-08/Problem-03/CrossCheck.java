import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("middle deletion");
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
            int[] a = r.ints(1+r.nextInt(80),1,100).toArray();
            int[] want = new int[a.length-1];
            for (int i=0; i<want.length; i++) want[i] = a[i<a.length/2 ? i : i+1];
            expect(s.deleteMiddle(list(a)),want);
        }
    }
}
