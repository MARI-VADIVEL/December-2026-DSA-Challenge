import java.util.Arrays;
class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    // Direct minimax of Alice's total score, not of suffix score differences.
    private static int aliceScore(int[] a,int i,boolean alice){
        if(i==a.length)return 0;
        int best=alice?Integer.MIN_VALUE:Integer.MAX_VALUE,sum=0;
        for(int k=i;k<a.length && k<i+3;k++){
            sum+=a[k];
            int value=aliceScore(a,k+1,!alice)+(alice?sum:0);
            best=alice?Math.max(best,value):Math.min(best,value);
        }
        return best;
    }
    private static String winner(int[] a){
        int total=Arrays.stream(a).sum(),alice=aliceScore(a,0,true);
        return alice>total-alice?"Alice":alice<total-alice?"Bob":"Tie";
    }
    private static void enumerate(int[] a,int i){
        if(i==a.length){check(new Solution().stoneGameIII(a).equals(winner(a)),Arrays.toString(a));return;}
        for(int v:new int[]{-3,0,2}){a[i]=v;enumerate(a,i+1);}
    }
    public static void main(String[] args){
        for(int n=1;n<=7;n++)enumerate(new int[n],0);
        System.out.println("PASS stone game alternating minimax oracle");
    }
}
