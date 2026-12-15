class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.diameterOfBinaryTree(TreeNode.tree(7)) == 0)) throw new AssertionError("Case 1");
        if (!(s.diameterOfBinaryTree(TreeNode.tree(1,2,null,3)) == 2)) throw new AssertionError("Case 2");
        if (!(s.diameterOfBinaryTree(TreeNode.tree(0,1,null,2,3,4,null,null,5)) == 4)) throw new AssertionError("Case 3");
    }


}
