class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maxSumBST(TreeNode.tree(-2,-3,-1)) == 0)) throw new AssertionError("Case 1");
        if (!(s.maxSumBST(TreeNode.tree(5,2,4,1,3)) == 6)) throw new AssertionError("Case 2");
        if (!(s.maxSumBST(TreeNode.tree(3,3)) == 3)) throw new AssertionError("Case 3");
        if (!(s.maxSumBST(TreeNode.tree(2,-1,4)) == 5)) throw new AssertionError("Case 4");
    }

}
