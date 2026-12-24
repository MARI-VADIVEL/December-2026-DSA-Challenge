import java.util.Arrays;
class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    private static int brute(int[] a){
        int best=0;
        for(int mask=0;mask<(1<<a.length);mask++){
            if((mask&(mask<<1))!=0)continue;
            int sum=0;for(int i=0;i<a.length;i++)if((mask&(1<<i))!=0)sum+=a[i];
            best=Math.max(best,sum);
        }
        return best;
    }
    private static void enumerate(int[] a,int i){
        if(i==a.length){check(new Solution().rob(a)==brute(a),Arrays.toString(a));return;}
        for(int v=0;v<=3;v++){a[i]=v;enumerate(a,i+1);}
    }
    public static void main(String[] args){
        for(int n=1;n<=7;n++)enumerate(new int[n],0);
        System.out.println("PASS house robber subset oracle");
    }
}
