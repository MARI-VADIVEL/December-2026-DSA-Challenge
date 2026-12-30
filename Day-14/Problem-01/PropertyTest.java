import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("diameter across unequal branches");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int a=0; a<20; a++) for (int b=0; b<20; b++) {
            TreeNode root=new TreeNode(0), x=root, y=root;
            for (int i=0; i<a; i++) x=x.left=new TreeNode(-i);
            for (int i=0; i<b; i++) y=y.right=new TreeNode(i);
            check(s.diameterOfBinaryTree(root)==a+b);
        }
    }
}
