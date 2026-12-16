class Shapes {
    static TreeNode build(int low, int high, int seed) {
        if (low > high) return null;
        int key = low + Math.floorMod(seed, high - low + 1);
        TreeNode node = new TreeNode(key);
        node.left = build(low, key - 1, seed * 31 + 3);
        node.right = build(key + 1, high, seed * 17 + 1);
        return node;
    }
}
