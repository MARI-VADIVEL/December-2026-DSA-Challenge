import java.util.*;

class BoundaryTest {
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
        ListNode[] lists = new ListNode[10000];
        for (int i=0; i<lists.length; i++) lists[i] = list(i%2==0 ? 10000 : -10000);
        int[] want = new int[10000];
        Arrays.fill(want,0,5000,-10000);
        Arrays.fill(want,5000,10000,10000);
        expect(s.mergeKLists(lists),want);
        check(s.mergeKLists(new ListNode[10000]) == null);
    }
}
