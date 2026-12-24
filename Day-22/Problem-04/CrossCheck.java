import java.util.*;
class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    // A BFS edge subtracts a square: first visit to zero minimizes the number of terms.
    private static int bfs(int n){
        int[] dist=new int[n+1];Arrays.fill(dist,-1);dist[n]=0;
        ArrayDeque<Integer> q=new ArrayDeque<>();q.add(n);
        while(!q.isEmpty()){
            int x=q.remove();
            if(x==0)return dist[x];
            for(int j=1;j*j<=x;j++){
                int y=x-j*j;
                if(dist[y]<0){dist[y]=dist[x]+1;q.add(y);}
            }
        }
        throw new AssertionError("unreachable");
    }
    public static void main(String[] args){
        for(int n=1;n<=180;n++)check(new Solution().numSquares(n)==bfs(n),"n="+n);
        System.out.println("PASS perfect squares BFS oracle");
    }
}
