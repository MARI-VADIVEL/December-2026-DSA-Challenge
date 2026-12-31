import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("inclusive range sums");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int seed=1; seed<=60; seed++) {
            TreeNode root=Shapes.build(1,31,seed);
            for (int k=2; k<30; k++)
                check(s.rangeSumBST(root,2,k)+s.rangeSumBST(root,k+1,30)==464);
        }
    }
}
