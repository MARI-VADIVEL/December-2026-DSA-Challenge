import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("rank across tree shapes");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int seed=1; seed<=40; seed++) {
            TreeNode root=Shapes.build(1,50,seed);
            for (int k=50; k>0; k--) check(s.kthSmallest(root,k)==k);
        }
    }
}
