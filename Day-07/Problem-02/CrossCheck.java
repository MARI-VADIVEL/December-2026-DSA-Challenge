import java.util.*;

class CrossCheck {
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
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int a = r.nextInt(1400), b = a + 1 + r.nextInt(39);
            int c = r.nextInt(1400), d = c + 1 + r.nextInt(39);
            boolean overlap = false;
            for (int m = a; m <= b; m++) overlap |= c <= m && m <= d;
            check(s.haveConflict(event(a,b), event(c,d)) == overlap);
        }
    }
}
