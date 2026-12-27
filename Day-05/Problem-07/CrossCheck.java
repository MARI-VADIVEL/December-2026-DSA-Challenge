import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("matrix rectangles: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<200;t++){int m=1+r.nextInt(5),n=1+r.nextInt(5),target=r.nextInt(11)-5;int[][] a=new int[m][n];for(int[] row:a)for(int j=0;j<n;j++)row[j]=r.nextInt(7)-3;int want=0;for(int i=0;i<m;i++)for(int j=0;j<n;j++)for(int u=i;u<m;u++)for(int v=j;v<n;v++){int sum=0;for(int x=i;x<=u;x++)for(int y=j;y<=v;y++)sum+=a[x][y];if(sum==target)want++;}
        check(s.numSubmatrixSumTarget(a,target)==want);}
        
    }
}
