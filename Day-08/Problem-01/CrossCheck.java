import java.util.*;

class CrossCheck {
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
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int[] a = r.ints(1+r.nextInt(30),0,2).toArray();
            StringBuilder bits = new StringBuilder();
            for (int x : a) bits.append(x);
            check(s.getDecimalValue(list(a)) == Integer.parseInt(bits.toString(),2));
        }
    }
}
