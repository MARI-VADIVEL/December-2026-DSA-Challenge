class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode root = new TreeNode(1000);
        TreeNode tail = root;
        for (int i = 1; i < 30000; i++) {
            tail.right = new TreeNode(1000);
            tail = tail.right;
        }
        if (s.maxPathSum(root) != 30000000) throw new AssertionError("Maximum chain");
    }


}
