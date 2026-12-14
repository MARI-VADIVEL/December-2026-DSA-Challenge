import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        Node chain = new Node(999);
        for (int i = 998; i >= 0; i--) chain = new Node(i, chain);
        List<Integer> deep = s.preorder(chain);
        if (deep.size() != 1000 || deep.get(999) != 999) throw new AssertionError("Depth");
        Node[] children = new Node[9999];
        for (int i = 0; i < children.length; i++) children[i] = new Node(i+1);
        List<Integer> wide = s.preorder(new Node(0,children));
        if (wide.size() != 10000) throw new AssertionError("Width");
        for (int i = 0; i < wide.size(); i++) if (wide.get(i) != i) throw new AssertionError(i);
    }

}
