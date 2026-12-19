import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.findSmallestSetOfVertices(5,List.of(List.of(0,2),List.of(1,2),List.of(2,3))).equals(List.of(0,1,4)))) throw new AssertionError();
    }
}
