import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.destCity(List.of(List.of("B","C"),List.of("A","B"))).equals("C"))) throw new AssertionError();
        if (!(s.destCity(List.of(List.of("A","a"))).equals("a"))) throw new AssertionError();
    }
}
