class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 1; mask < 128; mask += 2) {
            for (int seed = 0; seed < 10; seed++) {
                TreeNode[] nodes = SmallTrees.nodes(mask, seed);
                int expected = 0;
                for (int i = 0; i < nodes.length; i++) {
                    TreeNode leaf = nodes[i];
                    if (leaf == null || leaf.left != null || leaf.right != null) continue;
                    String digits = "";
                    for (int j = i; ; j = (j - 1) / 2) {
                        digits = nodes[j].val + digits;
                        if (j == 0) break;
                    }
                    expected += Integer.parseInt(digits);
                }
                if (s.sumNumbers(nodes[0]) != expected) throw new AssertionError(mask);
            }
        }
    }


}
