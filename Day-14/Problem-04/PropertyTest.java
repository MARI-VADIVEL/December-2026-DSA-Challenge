import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("right view after branch exhaustion");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int d=1; d<=20; d++) {
            TreeNode root=TreeNode.tree(1,2,3), tail=root.left;
            List<Integer> want=new ArrayList<>(List.of(1,3));
            for (int i=0; i<d; i++) {
                tail=tail.left=new TreeNode(4+i);
                want.add(4+i);
            }
            check(s.rightSideView(root).equals(want));
            root.right.left=new TreeNode(99);
            want.set(2,99);
            check(s.rightSideView(root).equals(want));
        }
    }
}
