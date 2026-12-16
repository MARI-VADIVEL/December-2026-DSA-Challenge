class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode root = new TreeNode(1);
        TreeNode tail = root;
        for (int key = 2; key <= 20000; key++) {
            tail.right = new TreeNode(key);
            tail = tail.right;
        }
        if (s.rangeSumBST(root, 1, 20000) != 200010000) throw new AssertionError("Full chain");
        if (s.rangeSumBST(root, 20000, 20000) != 20000) throw new AssertionError("Last key");
    }

}
