import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("range XOR: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<200;t++){int n=1+r.nextInt(20);int[] a=r.ints(n,1,1000000001).toArray();int[][] q=new int[n*(n+1)/2][2];int[] want=new int[q.length];int at=0;for(int i=0;i<n;i++)for(int j=i;j<n;j++){q[at]=new int[]{i,j};for(int k=i;k<=j;k++)want[at]^=a[k];at++;}
        check(Arrays.equals(s.xorQueries(a,q),want));}
        
    }
}
