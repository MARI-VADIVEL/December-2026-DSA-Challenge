class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maxPathSum(TreeNode.tree(-4,-8,-2)) == -2)) throw new AssertionError("Case 1");
        if (!(s.maxPathSum(TreeNode.tree(-10,9,20,null,null,15,7)) == 42)) throw new AssertionError("Case 2");
        if (!(s.maxPathSum(TreeNode.tree(1,-3,4)) == 5)) throw new AssertionError("Case 3");
    }


}
