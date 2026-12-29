import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("stack sequence relabeling");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int i=0; i<100; i++) {
            int a=i, b=500-i, c=600+i;
            check(s.validateStackSequences(new int[]{a,b,c}, new int[]{c,b,a}));
            check(!s.validateStackSequences(new int[]{a,b,c}, new int[]{c,a,b}));
        }
    }
}
