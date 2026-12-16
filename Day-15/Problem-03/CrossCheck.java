import java.util.Arrays;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int a = 0; a < 4; a++) {
            for (int b = 0; b < 4; b++) {
                for (int c = 0; c < 4; c++) {
                    for (int d = 0; d < 4; d++) {
                        TreeNode root = TreeNode.tree(a,b,c,null,d);
                        int[] order = {b,d,a,c};
                        boolean sorted = order[0] < order[1] && order[1] < order[2] && order[2] < order[3];
                        if (s.isValidBST(root) != sorted) throw new AssertionError(Arrays.toString(order));
                    }
                }
            }
        }
    }

}
