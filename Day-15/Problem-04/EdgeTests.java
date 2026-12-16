class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.kthSmallest(TreeNode.tree(3,2,null,1),1) == 1)) throw new AssertionError("Case 1");
        if (!(s.kthSmallest(TreeNode.tree(3,2,null,1),3) == 3)) throw new AssertionError("Case 2");
        if (!(s.kthSmallest(TreeNode.tree(5,3,7,2,4),3) == 4)) throw new AssertionError("Case 3");
    }

}
