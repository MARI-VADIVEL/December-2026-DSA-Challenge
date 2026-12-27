import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("sign counts: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<300;t++){int[] a=r.ints(1+r.nextInt(30),-10,11).sorted().toArray();int p=0,n=0;for(int v:a){if(v>0)p++;if(v<0)n++;}
        check(s.maximumCount(a)==Math.max(p,n));}
        
    }
}
