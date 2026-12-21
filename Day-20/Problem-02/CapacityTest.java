import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] grid = new int[100][100];
        if (s.shortestPathBinaryMatrix(grid) != 100) throw new AssertionError();
    }
}
