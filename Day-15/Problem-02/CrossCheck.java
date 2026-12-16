import java.util.List;
import java.util.ArrayList;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int a = 1; a <= 4; a++) {
            for (int b = 1; b <= 4; b++) {
                for (int c = 1; c <= 4; c++) {
                    if (a == b || a == c || b == c) continue;
                    TreeNode root = null;
                    for (int key : new int[]{a,b,c,10-a-b-c}) root = s.insertIntoBST(root, key);
                    List<Integer> values = new ArrayList<>();
                    inorder(root, values);
                    if (!values.equals(List.of(1,2,3,4))) throw new AssertionError(values);
                }
            }
        }
    }
    static void inorder(TreeNode node, List<Integer> values) {
        if (node == null) return;
        inorder(node.left, values);
        values.add(node.val);
        inorder(node.right, values);
    }
}
