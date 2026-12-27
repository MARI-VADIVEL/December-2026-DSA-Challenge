import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("shipping capacity: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<300;t++){int n=1+r.nextInt(8);int[] a=r.ints(n,1,21).toArray();int days=1+r.nextInt(n),want=Integer.MAX_VALUE;for(int mask=0;mask<(1<<(n-1));mask++){if(Integer.bitCount(mask)+1>days)continue;int sum=0,peak=0;for(int i=0;i<n;i++){sum+=a[i];if(i==n-1||(mask&(1<<i))!=0){peak=Math.max(peak,sum);sum=0;}
        }want=Math.min(want,peak);}
        check(s.shipWithinDays(a,days)==want);}
        
    }
}
