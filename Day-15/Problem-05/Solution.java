import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    private record Summary(boolean valid, int min, int max, int sum) {}
    private static final Summary EMPTY = new Summary(true, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
    private static final Summary INVALID = new Summary(false, 0, 0, 0);

    private static class Frame {
        final TreeNode node;
        int phase;
        Summary left = EMPTY;
        Summary right = EMPTY;

        Frame(TreeNode node) {
            this.node = node;
        }
    }

    public int maxSumBST(TreeNode root) {
        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(root));
        int best = 0;
        while (!stack.isEmpty()) {
            Frame f = stack.peek();
            if (f.phase == 0) {
                f.phase = 1;
                if (f.node.left != null) stack.push(new Frame(f.node.left));
            } else if (f.phase == 1) {
                f.phase = 2;
                if (f.node.right != null) stack.push(new Frame(f.node.right));
            } else {
                int key = f.node.val;
                Summary result = INVALID;
                if (f.left.valid() && f.right.valid() && f.left.max() < key && key < f.right.min()) {
                    int sum = key + f.left.sum() + f.right.sum();
                    result = new Summary(true, Math.min(f.left.min(), key), Math.max(f.right.max(), key), sum);
                    best = Math.max(best, sum);
                }
                stack.pop();
                if (!stack.isEmpty()) {
                    Frame parent = stack.peek();
                    if (parent.phase == 1) parent.left = result;
                    else parent.right = result;
                }
            }
        }
        return best;
    }
}
