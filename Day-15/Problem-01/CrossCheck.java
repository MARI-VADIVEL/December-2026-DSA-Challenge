class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int seed = 0; seed < 24; seed++) {
            TreeNode root = Shapes.build(1, 10, seed);
            for (int low = 1; low <= 11; low++) {
                for (int high = low; high <= 11; high++) {
                    int expected = scan(root, low, high);
                    if (s.rangeSumBST(root, low, high) != expected) throw new AssertionError(seed);
                }
            }
        }
    }
    static int scan(TreeNode node, int low, int high) {
        if (node == null) return 0;
        int value = low <= node.val && node.val <= high ? node.val : 0;
        return value + scan(node.left, low, high) + scan(node.right, low, high);
    }
}
