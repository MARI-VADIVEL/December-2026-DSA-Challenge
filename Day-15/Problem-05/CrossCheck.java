import java.util.List;
import java.util.ArrayList;
import java.util.Random;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        Random rng = new Random(1373);
        for (int trial = 0; trial < 500; trial++) {
            TreeNode root = randomTree(rng, 0);
            if (root != null && s.maxSumBST(root) != best(root)) throw new AssertionError(trial);
        }
    }
    static TreeNode randomTree(Random rng, int depth) {
        if (depth == 5 || rng.nextInt(4) == 0) return null;
        TreeNode node = new TreeNode(rng.nextInt(11) - 5);
        node.left = randomTree(rng, depth + 1);
        node.right = randomTree(rng, depth + 1);
        return node;
    }

    static int best(TreeNode node) {
        if (node == null) return 0;
        List<Integer> keys = new ArrayList<>();
        inorder(node, keys);
        boolean ordered = true;
        int sum = 0;
        for (int i = 0; i < keys.size(); i++) {
            sum += keys.get(i);
            if (i > 0 && keys.get(i - 1) >= keys.get(i)) ordered = false;
        }
        return Math.max(ordered ? sum : 0, Math.max(best(node.left), best(node.right)));
    }

    static void inorder(TreeNode node, List<Integer> keys) {
        if (node == null) return;
        inorder(node.left, keys);
        keys.add(node.val);
        inorder(node.right, keys);
    }
}
