import java.util.*;

class BoundaryTest {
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
        ListNode shared = list(1), longList = shared;
        for (int i=1; i<30000; i++) longList = new ListNode(1,longList);
        check(s.getIntersectionNode(shared,longList) == shared);
        check(s.getIntersectionNode(longList,list(1)) == null);
        check(s.getIntersectionNode(longList,longList) == longList);
    }
}
