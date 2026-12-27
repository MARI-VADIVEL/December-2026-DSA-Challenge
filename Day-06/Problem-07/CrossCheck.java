import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("pair distances: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<200;t++){int n=2+r.nextInt(12);int[] a=r.ints(n,0,101).toArray();int[] distances=new int[n*(n-1)/2];int at=0;for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)distances[at++]=Math.abs(a[i]-a[j]);Arrays.sort(distances);for(int k=1;k<=distances.length;k++)check(s.smallestDistancePair(a.clone(),k)==distances[k-1]);}
        
    }
}
