import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("matrix lookup: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int t=0;t<200;t++){int m=1+r.nextInt(6),n=1+r.nextInt(6),v=-100;int[][] a=new int[m][n];for(int[] row:a)for(int j=0;j<n;j++){v+=1+r.nextInt(5);row[j]=v;}
        for(int target=-101;target<=v+1;target++){boolean want=false;for(int[] row:a)for(int x:row)if(x==target)want=true;check(s.searchMatrix(a,target)==want);}
        }
    }
}
