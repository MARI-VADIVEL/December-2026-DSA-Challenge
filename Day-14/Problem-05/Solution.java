import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    private static class Frame {
        final TreeNode node;
        int phase;
        int left;
        int right;

        Frame(TreeNode node) {
            this.node = node;
        }
    }

    public int maxPathSum(TreeNode root) {
        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(root));
        int best = root.val;
        while (!stack.isEmpty()) {
            Frame f = stack.peek();
            if (f.phase == 0) {
                f.phase = 1;
                if (f.node.left != null) stack.push(new Frame(f.node.left));
            } else if (f.phase == 1) {
                f.phase = 2;
                if (f.node.right != null) stack.push(new Frame(f.node.right));
            } else {
                best = Math.max(best, f.node.val + f.left + f.right);
                int upward = Math.max(0, f.node.val + Math.max(f.left, f.right));
                stack.pop();
                if (!stack.isEmpty()) {
                    Frame parent = stack.peek();
                    if (parent.phase == 1) parent.left = upward;
                    else parent.right = upward;
                }
            }
        }
        return best;
    }
}
