import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("perfect squares: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int x=1;x<=20000;x++){boolean want=false;for(int j=1;j*j<=x;j++)if(j*j==x)want=true;check(s.isPerfectSquare(x)==want);}
        for(int t=0;t<1000;t++){int x=1+r.nextInt(Integer.MAX_VALUE-1);long root=(long)Math.sqrt(x);check(s.isPerfectSquare(x)==(root*root==x));}
        
    }
}
