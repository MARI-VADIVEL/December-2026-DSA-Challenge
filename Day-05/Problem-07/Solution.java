import java.util.HashMap;

class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean pairRows = rows <= cols;
        int shortSide = Math.min(rows, cols), longSide = Math.max(rows, cols);
        int count = 0;
        for (int first = 0; first < shortSide; first++) {
            int[] line = new int[longSide];
            for (int last = first; last < shortSide; last++) {
                int prefix = 0;
                HashMap<Integer, Integer> frequency = new HashMap<>();
                frequency.put(0, 1);
                for (int i = 0; i < longSide; i++) {
                    line[i] += pairRows ? matrix[last][i] : matrix[i][last];
                    prefix += line[i];
                    count += frequency.getOrDefault(prefix - target, 0);
                    frequency.put(prefix, frequency.getOrDefault(prefix, 0) + 1);
                }
            }
        }
        return count;
    }
}
