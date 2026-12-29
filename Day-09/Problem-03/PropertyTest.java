import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("signed postfix division");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int a=-19; a<=19; a++) for (int b=-7; b<=7; b++) {
            if (b==0) continue;
            int q=s.evalRPN(new String[]{""+a,""+b,"/"});
            int rem=a-q*b;
            check(Math.abs(rem)<Math.abs(b));
            check(rem==0 || Integer.signum(rem)==Integer.signum(a));
        }
    }
}
