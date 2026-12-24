import java.util.*;
class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    // Try every feasible ordered selection, without a heap or deadline sorting.
    private static int brute(int[][] a,int used,int elapsed){
        int best=0;
        for(int i=0;i<a.length;i++)if((used&(1<<i))==0 && elapsed+a[i][0]<=a[i][1])
            best=Math.max(best,1+brute(a,used|(1<<i),elapsed+a[i][0]));
        return best;
    }
    public static void main(String[] args){
        Random rng=new Random(630);
        for(int trial=0;trial<750;trial++){
            int[][] a=new int[1+rng.nextInt(7)][2];
            for(int[] c:a){c[0]=1+rng.nextInt(9);c[1]=1+rng.nextInt(20);}
            int expected=brute(a,0,0);
            check(new Solution().scheduleCourse(a)==expected,Arrays.deepToString(a));
        }
        System.out.println("PASS course scheduling permutation oracle");
    }
}
