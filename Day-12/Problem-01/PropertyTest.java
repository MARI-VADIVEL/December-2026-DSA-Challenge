import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("subset XOR multiplicity");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n=1; n<12; n++) {
            int[] a=new Random(n).ints(n,1,21).toArray();
            int[] b=Arrays.copyOf(a,n+1);
            b[n]=a[0];
            check(s.subsetXORSum(b)==2*s.subsetXORSum(a));
        }
    }
}
