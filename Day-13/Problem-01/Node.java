import java.util.Arrays;
import java.util.List;

class Node {
    int val;
    List<Node> children;

    Node(int val, Node... children) {
        this.val = val;
        this.children = Arrays.asList(children);
    }
}
