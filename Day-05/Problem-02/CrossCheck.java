import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("left-right sums: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<300;t++){int[] a=r.ints(1+r.nextInt(20),1,101).toArray();int[] want=new int[a.length];for(int i=0;i<a.length;i++){int l=0,h=0;for(int j=0;j<i;j++)l+=a[j];for(int j=i+1;j<a.length;j++)h+=a[j];want[i]=Math.abs(l-h);}
        check(Arrays.equals(s.leftRightDifference(a),want));}
        
    }
}
