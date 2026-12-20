import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(Arrays.equals(s.findRedundantConnection(new int[][]{{1,2},{2,3},{1,3},{3,4}}),new int[]{1,3}))) throw new AssertionError();
    }
}
