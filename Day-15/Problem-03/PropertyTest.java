import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("ancestor bounds");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int v=-50; v<=50; v++) {
            TreeNode root=TreeNode.tree(v,v-5,v+5,null,v-1);
            check(s.isValidBST(root));
            root.left.right.val=v;
            check(!s.isValidBST(root));
            root.left.right.val=v+1;
            check(!s.isValidBST(root));
        }
    }
}
