import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 64; mask++) {
            int[][] matrix = new int[4][4];
            int bit = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = i + 1; j < 4; j++) {
                    matrix[i][j] = matrix[j][i] = (mask >> bit++) & 1;
                }
            }
            for (int i = 0; i < 4; i++) matrix[i][i] = 1;
            int[][] closure = Arrays.stream(matrix).map(int[]::clone).toArray(int[][]::new);
            for (int k = 0; k < 4; k++)
                for (int i = 0; i < 4; i++)
                    for (int j = 0; j < 4; j++)
                        closure[i][j] |= closure[i][k] & closure[k][j];
            long expected = Arrays.stream(closure).map(Arrays::toString).distinct().count();
            if (s.findCircleNum(matrix) != expected) throw new AssertionError(mask);
        }
    }
}
