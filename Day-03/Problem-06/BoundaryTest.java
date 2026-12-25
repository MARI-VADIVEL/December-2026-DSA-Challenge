import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        int[] a=new int[100000];for(int i=0;i<a.length;i++)a[i]=100000-i;check(s.findLengthOfShortestSubarray(a)==99999,"descending");for(int i=0;i<a.length;i++)a[i]=i%50000;check(s.findLengthOfShortestSubarray(a)==49999,"two ascending runs sharing equal join");Arrays.fill(a,1000000000);check(s.findLengthOfShortestSubarray(a)==0,"constant maximum value");
        System.out.println("PASS shortest removal boundaries");
    }
}
