class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int seed = 0; seed < 64; seed++) {
            TreeNode root = Shapes.build(0, 16, seed);
            for (int rank = 1; rank <= 17; rank++) {
                if (s.kthSmallest(root, rank) != rank - 1) throw new AssertionError(rank);
            }
        }
    }

}
