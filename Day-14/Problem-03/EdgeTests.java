import java.util.List;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.largestValues(null).isEmpty())) throw new AssertionError("Case 1");
        if (!(s.largestValues(TreeNode.tree(Integer.MIN_VALUE)).equals(List.of(Integer.MIN_VALUE)))) throw new AssertionError("Case 2");
        if (!(s.largestValues(TreeNode.tree(-1,-7,-3)).equals(List.of(-1,-3)))) throw new AssertionError("Case 3");
    }


}
