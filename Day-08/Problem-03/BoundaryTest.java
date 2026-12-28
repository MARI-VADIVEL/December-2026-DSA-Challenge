import java.util.*;

class BoundaryTest {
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
        for (int n : new int[]{1,2,99999,100000}) {
            int[] a = java.util.stream.IntStream.rangeClosed(1,n).toArray();
            ListNode p = s.deleteMiddle(list(a));
            for (int i=0; i<n; i++) if (i!=n/2) {
                check(p!=null && p.val==i+1);
                p = p.next;
            }
            check(p==null);
        }
    }
}
