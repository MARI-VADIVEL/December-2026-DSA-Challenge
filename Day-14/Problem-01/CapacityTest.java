class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode root = new TreeNode(1);
        TreeNode tail = root;
        for (int i = 1; i < 10000; i++) {
            tail.right = new TreeNode(1);
            tail = tail.right;
        }
        if (s.diameterOfBinaryTree(root) != 9999) throw new AssertionError("Maximum chain");
    }


}
