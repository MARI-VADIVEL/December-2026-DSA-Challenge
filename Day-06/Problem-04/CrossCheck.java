import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("singleton: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int pairs=0;pairs<30;pairs++)for(int singleton=0;singleton<=pairs;singleton++){int[] a=new int[2*pairs+1];int at=0;for(int v=0;v<=pairs;v++){a[at++]=v;if(v!=singleton)a[at++]=v;}
        int want=0;for(int v:a)want^=v;check(s.singleNonDuplicate(a)==want);}
        
    }
}
