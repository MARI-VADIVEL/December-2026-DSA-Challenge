import java.util.*;
class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    private static int shortest(int[] a) {
        int[] d=new int[a.length];Arrays.fill(d,-1);d[0]=0;
        ArrayDeque<Integer> q=new ArrayDeque<>();q.add(0);
        while(!q.isEmpty()){
            int i=q.remove();if(i==a.length-1)return d[i];
            for(int j=i+1;j<a.length && j<=i+a[i];j++) if(d[j]<0){d[j]=d[i]+1;q.add(j);}
        }
        return -1;
    }
    private static void enumerate(int[] a,int i){
        if(i==a.length){int d=shortest(a);if(d>=0)check(new Solution().jump(a)==d,Arrays.toString(a));return;}
        for(int v=0;v<=3;v++){a[i]=v;enumerate(a,i+1);}
    }
    public static void main(String[] args){
        for(int n=1;n<=8;n++)enumerate(new int[n],0);
        System.out.println("PASS reachable jump arrays versus BFS");
    }
}
