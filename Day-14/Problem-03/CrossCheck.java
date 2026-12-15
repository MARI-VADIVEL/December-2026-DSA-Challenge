import java.util.List;
import java.util.ArrayList;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 1; mask < 128; mask += 2) {
            for (int seed = 0; seed < 10; seed++) {
                TreeNode[] nodes = SmallTrees.nodes(mask, seed);
                List<Integer> expected = new ArrayList<>();
                for (int start = 0; start < 7; start = 2 * start + 1) {
                    int maximum = Integer.MIN_VALUE;
                    for (int i = start; i <= start * 2; i++) {
                        if (nodes[i] != null) maximum = Math.max(maximum, nodes[i].val);
                    }
                    if (maximum != Integer.MIN_VALUE) expected.add(maximum);
                }
                if (!s.largestValues(nodes[0]).equals(expected)) throw new AssertionError(mask);
            }
        }
    }


}
