import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("run deletion cascades");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int k=2; k<=50; k++) {
            for (int i=1; i<k; i++) {
                String a="a".repeat(i)+"b".repeat(k)+"a".repeat(k-i);
                check(s.removeDuplicates(a,k).isEmpty());
                check(s.removeDuplicates("z"+a+"y",k).equals("zy"));
            }
        }
    }
}
