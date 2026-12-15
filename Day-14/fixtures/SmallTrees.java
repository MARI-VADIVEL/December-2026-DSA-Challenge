class SmallTrees {
    static TreeNode[] nodes(int mask, int seed) {
        TreeNode[] nodes = new TreeNode[7];
        for (int i = 0; i < nodes.length; i++) {
            if ((mask & (1 << i)) == 0) continue;
            if (i > 0 && nodes[(i - 1) / 2] == null) continue;
            nodes[i] = new TreeNode((i * 7 + seed * 3) % 10);
            if (i > 0) {
                TreeNode parent = nodes[(i - 1) / 2];
                if (i % 2 == 1) parent.left = nodes[i];
                else parent.right = nodes[i];
            }
        }
        return nodes;
    }
}
