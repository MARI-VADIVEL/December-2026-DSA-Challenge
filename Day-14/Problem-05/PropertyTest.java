import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("maximum path through a fork");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int p=-30; p<=30; p++) {
            TreeNode root=TreeNode.tree(p,4,null,6,7);
            check(s.maxPathSum(root)==Math.max(17,p+11));
            check(s.maxPathSum(TreeNode.tree(-8,-2,-9))==-2);
        }
    }
}
