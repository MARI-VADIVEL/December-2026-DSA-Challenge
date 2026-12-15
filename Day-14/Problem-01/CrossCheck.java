class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 1; mask < 128; mask += 2) {
            for (int seed = 0; seed < 10; seed++) {
                TreeNode[] nodes = SmallTrees.nodes(mask, seed);
                int expected = 0;
                for (int i = 0; i < nodes.length; i++) {
                    if (nodes[i] != null) expected = Math.max(expected, bestPath(nodes, i, -1, 0));
                }
                if (s.diameterOfBinaryTree(nodes[0]) != expected) throw new AssertionError(mask);
            }
        }
    }

    static int bestPath(TreeNode[] nodes, int at, int previous, int value) {
        int best = value;
        int[] neighbors = {at == 0 ? -1 : (at - 1) / 2, 2 * at + 1, 2 * at + 2};
        for (int next : neighbors) {
            if (next < 0 || next >= nodes.length || next == previous || nodes[next] == null) continue;
            best = Math.max(best, bestPath(nodes, next, at, value + 1));
        }
        return best;
    }
}
