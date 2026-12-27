import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("altitude: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<300;t++){int[] a=r.ints(1+r.nextInt(20),-100,101).toArray();int best=0;for(int end=1;end<=a.length;end++){int sum=0;for(int j=0;j<end;j++)sum+=a[j];best=Math.max(best,sum);}
         check(s.largestAltitude(a)==best);}
        
    }
}
