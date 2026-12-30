import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("decimal path extension");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int d=0; d<=9; d++) {
            TreeNode root=TreeNode.tree(1,2,3);
            int base=s.sumNumbers(root);
            root.left.left=new TreeNode(d);
            root.right.right=new TreeNode(d);
            check(base==25 && s.sumNumbers(root)==10*base+2*d);
        }
    }
}
