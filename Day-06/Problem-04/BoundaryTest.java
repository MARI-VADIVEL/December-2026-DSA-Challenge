import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("singleton: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[99999];for(int i=0;i<a.length;i++)a[i]=i/2;check(s.singleNonDuplicate(a)==49999);for(int i=0;i<a.length;i++)a[i]=(i+1)/2;check(s.singleNonDuplicate(a)==0);
    }
}
