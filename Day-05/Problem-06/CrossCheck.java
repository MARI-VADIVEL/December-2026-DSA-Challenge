import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("divisible ranges: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<400;t++){int[] a=r.ints(1+r.nextInt(20),-30,31).toArray();int k=2+r.nextInt(15),want=0;for(int i=0;i<a.length;i++){long sum=0;for(int j=i;j<a.length;j++){sum+=a[j];if(sum%k==0)want++;}
        }check(s.subarraysDivByK(a,k)==want);}
        
    }
}
