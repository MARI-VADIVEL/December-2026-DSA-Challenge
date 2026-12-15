import java.util.ArrayDeque;
import java.util.Queue;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int value) {
        val = value;
    }

    static TreeNode tree(Integer... values) {
        if (values.length == 0) return null;
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> parents = new ArrayDeque<>();
        parents.add(root);
        int i = 1;
        while (i < values.length) {
            TreeNode parent = parents.remove();
            if (values[i] != null) parents.add(parent.left = new TreeNode(values[i]));
            i++;
            if (i < values.length && values[i] != null) parents.add(parent.right = new TreeNode(values[i]));
            i++;
        }
        return root;
    }
}
