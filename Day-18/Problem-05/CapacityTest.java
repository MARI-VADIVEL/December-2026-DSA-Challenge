import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int n = 50000;
        int[] duration = new int[n];
        Arrays.fill(duration, 10000);
        int[][] chain = new int[n - 1][2];
        for (int i = 1; i < n; i++) chain[i-1] = new int[]{i,i+1};
        if (s.minimumTime(n,chain,duration) != 500000000) throw new AssertionError();
    }
}
