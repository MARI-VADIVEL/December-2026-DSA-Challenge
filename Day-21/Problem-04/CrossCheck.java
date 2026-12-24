import java.util.*;
class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    // Every interval lies on [-3,3], so try every subset of integer arrow positions.
    private static int brute(int[][] intervals) {
        int best=7;
        for(int mask=0;mask<128;mask++){
            boolean all=true;
            for(int[] p:intervals){
                boolean hit=false;
                for(int x=p[0];x<=p[1];x++)if((mask&(1<<(x+3)))!=0){hit=true;break;}
                if(!hit){all=false;break;}
            }
            if(all)best=Math.min(best,Integer.bitCount(mask));
        }
        return best;
    }
    public static void main(String[] args){
        Random rng=new Random(452);
        for(int trial=0;trial<2500;trial++){
            int[][] p=new int[1+rng.nextInt(8)][2];
            for(int[] v:p){int a=rng.nextInt(7)-3,b=rng.nextInt(7)-3;v[0]=Math.min(a,b);v[1]=Math.max(a,b);}
            int want=brute(p),actual=new Solution().findMinArrowShots(p);
            check(actual==want,Arrays.deepToString(p));
        }
        System.out.println("PASS arrow placement exhaustive oracle");
    }
}
