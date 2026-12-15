import java.util.List;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.rightSideView(null).isEmpty())) throw new AssertionError("Case 1");
        if (!(s.rightSideView(TreeNode.tree(1,2,3,null,5)).equals(List.of(1,3,5)))) throw new AssertionError("Case 2");
        if (!(s.rightSideView(TreeNode.tree(1,null,2,3)).equals(List.of(1,2,3)))) throw new AssertionError("Case 3");
    }


}
