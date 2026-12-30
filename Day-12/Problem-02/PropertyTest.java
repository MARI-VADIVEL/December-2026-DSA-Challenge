import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("power decomposition");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n=-28; n<=28; n++) {
            int half=n/2;
            check(s.myPow(2,n)==Math.scalb(1.0,n));
            check(s.myPow(2,n)==s.myPow(2,half)*s.myPow(2,n-half));
        }
    }
}
