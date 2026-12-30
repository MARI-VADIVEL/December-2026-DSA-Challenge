import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("tile sequence multiplicities");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n=1; n<=6; n++) {
            int expected=n+(n+1)*(n+2)/2;
            check(s.numTilePossibilities("A".repeat(n)+"B")==expected);
            check(s.numTilePossibilities("Z"+"Y".repeat(n))==expected);
        }
    }
}
