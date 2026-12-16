import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    private record Visit(TreeNode node, long low, long high) {}

    public boolean isValidBST(TreeNode root) {
        Deque<Visit> stack = new ArrayDeque<>();
        stack.push(new Visit(root, Long.MIN_VALUE, Long.MAX_VALUE));
        while (!stack.isEmpty()) {
            Visit visit = stack.pop();
            TreeNode node = visit.node();
            if (node.val <= visit.low() || node.val >= visit.high()) return false;
            if (node.left != null) stack.push(new Visit(node.left, visit.low(), node.val));
            if (node.right != null) stack.push(new Visit(node.right, node.val, visit.high()));
        }
        return true;
    }
}
