import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int rangeSumBST(TreeNode root, int low, int high) {
        int sum = 0;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            if (low <= node.val && node.val <= high) sum += node.val;
            if (node.val > low && node.left != null) stack.push(node.left);
            if (node.val < high && node.right != null) stack.push(node.right);
        }
        return sum;
    }
}
