import java.util.*;
class CrossCheck {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    private static boolean reachable(int[] a) {
        boolean[] seen=new boolean[a.length]; seen[0]=true;
        ArrayDeque<Integer> q=new ArrayDeque<>(); q.add(0);
        while(!q.isEmpty()) {
            int i=q.remove();
            if(i==a.length-1) return true;
            for(int j=i+1;j<a.length && j<=i+a[i];j++) if(!seen[j]) {seen[j]=true;q.add(j);}
        }
        return false;
    }
    private static void enumerate(int[] a,int i) {
        if(i==a.length){check(new Solution().canJump(a)==reachable(a),Arrays.toString(a));return;}
        for(int v=0;v<=4;v++){a[i]=v;enumerate(a,i+1);}
    }
    public static void main(String[] args){
        for(int n=1;n<=7;n++)enumerate(new int[n],0);
        System.out.println("PASS jump reachability BFS cross-check");
    }
}
