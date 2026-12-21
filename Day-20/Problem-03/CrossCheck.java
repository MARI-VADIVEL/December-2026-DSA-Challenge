import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int code = 0; code < 729; code++) {
            int[] cells = new int[6];
            int digits = code;
            for (int i = 0; i < 6; i++) {
                cells[i] = digits % 3;
                digits /= 3;
            }
            int[][] grid = {Arrays.copyOfRange(cells,0,3),Arrays.copyOfRange(cells,3,6)};
            int minutes = 0;
            while (true) {
                int[] next = cells.clone();
                for (int i = 0; i < 6; i++)
                    for (int j = 0; j < 6; j++)
                        if (cells[i] == 1 && cells[j] == 2 && Math.abs(i/3-j/3)+Math.abs(i%3-j%3) == 1)
                            next[i] = 2;
                if (Arrays.equals(cells,next)) break;
                cells = next;
                minutes++;
            }
            int expected = Arrays.stream(cells).anyMatch(x -> x == 1) ? -1 : minutes;
            if (s.orangesRotting(grid) != expected) throw new AssertionError(code);
        }
    }
}
