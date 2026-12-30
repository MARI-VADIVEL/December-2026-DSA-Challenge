import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("gold path restoration");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int v=1; v<=20; v++) {
            int[][] a={{v,2,0},{0,3,4}};
            int[][] b={{2*v,0},{4,6},{0,8}};
            check(s.getMaximumGold(a)==v+9);
            check(Arrays.deepEquals(a,new int[][]{{v,2,0},{0,3,4}}));
            check(s.getMaximumGold(b)==2*(v+9));
        }
    }
}
