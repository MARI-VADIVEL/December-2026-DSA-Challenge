import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        int[] a=new int[100000];Arrays.fill(a,100000);check(s.maximumSubarraySum(a,1)==100000L,"single maximum");check(s.maximumSubarraySum(a,2)==0,"duplicate only");for(int i=0;i<a.length;i++)a[i]=Math.min(i+1,99999);check(s.maximumSubarraySum(a,99999)==4999950000L,"large valid window followed by duplicate");
        System.out.println("PASS distinct window sums boundaries");
    }
}
