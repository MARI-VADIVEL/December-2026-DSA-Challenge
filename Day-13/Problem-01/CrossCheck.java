import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        Random rng = new Random(589);
        for (int trial = 0; trial < 100; trial++) {
            List<Node> nodes = new ArrayList<>();
            for (int i = 0; i < 40; i++) {
                Node node = new Node(i % 8);
                node.children = new ArrayList<>();
                if (i > 0) nodes.get(rng.nextInt(i)).children.add(node);
                nodes.add(node);
            }
            List<Integer> expected = new ArrayList<>();
            visit(nodes.get(0), expected);
            if (!s.preorder(nodes.get(0)).equals(expected)) throw new AssertionError(trial);
        }
    }
    private static void visit(Node node, List<Integer> order) {
        order.add(node.val);
        for (Node child : node.children) visit(child, order);
    }
}
