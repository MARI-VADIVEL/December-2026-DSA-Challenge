import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("multiway list merging");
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
            ListNode[] lists = new ListNode[r.nextInt(15)];
            List<Integer> values = new ArrayList<>();
            for (int i=0; i<lists.length; i++) {
                int[] a = r.ints(r.nextInt(10),-10,11).sorted().toArray();
                lists[i] = list(a);
                for (int x : a) values.add(x);
            }
            expect(s.mergeKLists(lists),values.stream().mapToInt(Integer::intValue).sorted().toArray());
        }
    }
}
