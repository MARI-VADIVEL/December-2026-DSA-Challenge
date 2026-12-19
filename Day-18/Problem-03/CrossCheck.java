import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 1; mask < 512; mask++) {
            boolean[][] reach = new boolean[3][3];
            List<int[]> pairs = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if ((mask & (1 << (3*i+j))) == 0) continue;
                    reach[i][j] = true;
                    pairs.add(new int[]{j,i});
                }
            }
            for (int k = 0; k < 3; k++)
                for (int i = 0; i < 3; i++)
                    for (int j = 0; j < 3; j++)
                        reach[i][j] |= reach[i][k] && reach[k][j];
            boolean cycle = reach[0][0] || reach[1][1] || reach[2][2];
            if (s.canFinish(3,pairs.toArray(int[][]::new)) == cycle) throw new AssertionError(mask);
        }
    }
}
