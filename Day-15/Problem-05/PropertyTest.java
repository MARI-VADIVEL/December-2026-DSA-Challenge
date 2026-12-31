import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("maximum BST subtree selection");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int x=1; x<=100; x++) {
            check(s.maxSumBST(TreeNode.tree(4*x,2*x,6*x))==12*x);
            check(s.maxSumBST(TreeNode.tree(4*x,6*x,2*x))==6*x);
            check(s.maxSumBST(new TreeNode(-x))==0);
        }
    }
}
