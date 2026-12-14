import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!s.preorder(null).isEmpty()) throw new AssertionError("Empty tree");
        if (!s.preorder(new Node(3)).equals(List.of(3))) throw new AssertionError("Leaf");
        Node root = new Node(7, new Node(2, new Node(9)), new Node(5));
        if (!s.preorder(root).equals(List.of(7,2,9,5))) throw new AssertionError("Sibling order");
    }

}
