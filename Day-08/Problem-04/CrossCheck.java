import java.util.*;

class CrossCheck {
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
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int[] a = r.ints(r.nextInt(60),-5,6).toArray();
            int x = r.nextInt(9)-4;
            int[] want = Arrays.stream(a).boxed().sorted(Comparator.comparingInt(v -> v<x ? 0 : 1))
                .mapToInt(Integer::intValue).toArray();
            expect(s.partition(list(a),x),want);
        }
    }
}
