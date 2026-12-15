class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.sumNumbers(TreeNode.tree(0)) == 0)) throw new AssertionError("Case 1");
        if (!(s.sumNumbers(TreeNode.tree(0,null,7)) == 7)) throw new AssertionError("Case 2");
        if (!(s.sumNumbers(TreeNode.tree(4,9,0,5,1)) == 1026)) throw new AssertionError("Case 3");
    }


}
