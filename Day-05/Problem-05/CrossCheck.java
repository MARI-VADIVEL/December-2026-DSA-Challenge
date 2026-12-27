import java.util.*;

class CrossCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("binary balance: "+ "CrossCheck failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261227L);
        for(int n=1;n<=11;n++)for(int mask=0;mask<(1<<n);mask++){int[] a=new int[n];for(int i=0;i<n;i++)a[i]=(mask>>i)&1;int want=0;for(int i=0;i<n;i++){int ones=0;for(int j=i;j<n;j++){ones+=a[j];if(2*ones==j-i+1)want=Math.max(want,j-i+1);}
        }check(s.findMaxLength(a)==want);}
        
    }
}
