import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("shared node identity");
    }

    static ListNode list(int... values) {
        ListNode head = null;
        for (int i=values.length-1; i>=0; i--) head = new ListNode(values[i],head);
        return head;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            ListNode common = r.nextBoolean() ? list(7,7,8) : null;
            ListNode a = common, b = common;
            for (int i=r.nextInt(12)+1; i>0; i--) a = new ListNode(7,a);
            for (int i=r.nextInt(12)+1; i>0; i--) b = new ListNode(7,b);
            check(s.getIntersectionNode(a,b) == common);
        }
    }
}
