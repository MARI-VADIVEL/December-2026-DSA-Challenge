class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(!s.isValidBST(TreeNode.tree(5,2,8,null,null,4,9)))) throw new AssertionError("Case 1");
        if (!(!s.isValidBST(TreeNode.tree(3,3)))) throw new AssertionError("Case 2");
        if (!(s.isValidBST(TreeNode.tree(0,Integer.MIN_VALUE,Integer.MAX_VALUE)))) throw new AssertionError("Case 3");
    }

}
