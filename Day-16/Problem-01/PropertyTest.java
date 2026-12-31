import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("stream rank translation");
    }

    public static void main(String[] args) {
        for (int k=1; k<=20; k++) {
            int[] base=new int[k], shifted=new int[k];
            Arrays.fill(shifted,10);
            KthLargest a=new KthLargest(k,base), b=new KthLargest(k,shifted);
            int prev=0;
            for (int i=0; i<150; i++) {
                int x=(i*17)%43-21, now=a.add(x);
                check(now>=prev && b.add(x+10)==now+10);
                prev=now;
            }
        }
    }
}
