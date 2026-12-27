import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("split sums: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<300;t++){int[] a=r.ints(2+r.nextInt(20),-100000,100001).toArray();int want=0;for(int i=1;i<a.length;i++){long l=0,h=0;for(int j=0;j<i;j++)l+=a[j];for(int j=i;j<a.length;j++)h+=a[j];if(l>=h)want++;}
        check(s.waysToSplitArray(a)==want);}
        
    }
}
