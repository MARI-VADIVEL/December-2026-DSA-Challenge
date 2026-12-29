import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("discount translation");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int d=1; d<=900; d++) {
            int[] out=s.finalPrices(new int[]{8+d,4+d,4+d,6+d});
            check(Arrays.equals(out,new int[]{4,0,4+d,6+d}));
        }
    }
}
