import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] star = new int[12][];
        star[0] = java.util.stream.IntStream.range(1, 12).toArray();
        for (int leaf = 1; leaf < 12; leaf++) star[leaf] = new int[]{0};
        // Nine inner leaves cost two edges each, and the endpoints cost one each.
        if (s.shortestPathLength(star) != 20) throw new AssertionError();
    }
}
