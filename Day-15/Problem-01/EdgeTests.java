class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.rangeSumBST(TreeNode.tree(8,3,12,1,6),3,8) == 17)) throw new AssertionError("Case 1");
        if (!(s.rangeSumBST(TreeNode.tree(8,3,12),8,8) == 8)) throw new AssertionError("Case 2");
        if (!(s.rangeSumBST(TreeNode.tree(8,3,12),4,7) == 0)) throw new AssertionError("Case 3");
    }

}
