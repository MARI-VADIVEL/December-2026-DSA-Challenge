import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("negative level maxima");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int d=-100; d<=100; d++) {
            TreeNode a=TreeNode.tree(d-8,d-9,d-4,d-7,null,null,d-3);
            TreeNode b=TreeNode.tree(d-8,d-4,d-9,d-3,null,null,d-7);
            List<Integer> want=List.of(d-8,d-4,d-3);
            check(s.largestValues(a).equals(want));
            check(s.largestValues(b).equals(want));
        }
    }
}
