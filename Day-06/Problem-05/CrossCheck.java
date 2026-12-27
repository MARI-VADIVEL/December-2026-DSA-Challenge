import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("divisor feasibility: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<300;t++){int n=1+r.nextInt(15);int[] a=r.ints(n,1,41).toArray();int limit=n+r.nextInt(100),want=1;while(true){int sum=0;for(int v:a)sum+=(v+want-1)/want;if(sum<=limit)break;want++;}
        check(s.smallestDivisor(a,limit)==want);}
        
    }
}
