class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode root = new TreeNode(1);
        TreeNode tail = root;
        for (int key = 2; key <= 40000; key++) {
            tail.right = new TreeNode(key);
            tail = tail.right;
        }
        if (s.maxSumBST(root) != 800020000) throw new AssertionError("Full chain");
    }

}
