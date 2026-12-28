import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("binary list conversion");
    }

    static ListNode list(int... values) {
        ListNode head = null;
        for (int i=values.length-1; i>=0; i--) head = new ListNode(values[i],head);
        return head;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a = new int[30];
        for (int i=0; i<30; i++) {
            a[i] = 1;
            check(s.getDecimalValue(list(a)) == (1 << (29-i)));
            a[i] = 0;
        }
        Arrays.fill(a,1);
        check(s.getDecimalValue(list(a)) == (1<<30)-1);
    }
}
