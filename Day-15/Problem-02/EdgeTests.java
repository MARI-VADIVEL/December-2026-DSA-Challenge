class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.insertIntoBST(null,4).val == 4)) throw new AssertionError("Case 1");
        if (!(s.insertIntoBST(TreeNode.tree(8,3,12,1,6),5).left.right.left.val == 5)) throw new AssertionError("Case 2");
        if (!(s.insertIntoBST(TreeNode.tree(3),4).right.val == 4)) throw new AssertionError("Case 3");
    }

}
