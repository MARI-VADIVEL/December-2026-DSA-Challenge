import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("closed event endpoints");
    }

    static String[] event(int a, int b) {
        return new String[]{time(a), time(b)};
    }
    static String time(int m) {
        return String.format(Locale.ROOT, "%02d:%02d", m/60, m%60);
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int m = 1; m < 1438; m++) {
            check(s.haveConflict(event(0,m), event(m,1439)));
            check(!s.haveConflict(event(m+1,1439), event(0,m)));
        }
    }
}
