import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("preorder subtree boundaries");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int i=1; i<=100; i++) {
            Node a=new Node(i,new Node(i+1),new Node(i+2));
            Node b=new Node(i+3);
            check(s.preorder(new Node(0,a,b)).equals(List.of(0,i,i+1,i+2,i+3)));
            check(s.preorder(new Node(0,b,a)).equals(List.of(0,i+3,i,i+1,i+2)));
        }
    }
}
