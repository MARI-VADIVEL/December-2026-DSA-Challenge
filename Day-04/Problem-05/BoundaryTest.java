import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        int[] a=new int[100000];Arrays.fill(a,1000000000);check(s.maxSubarrayLength(a,99999)==99999,"cap just below length");for(int i=0;i<a.length;i++)a[i]=1+i%2;check(s.maxSubarrayLength(a,1)==2,"alternating cap one");check(s.maxSubarrayLength(a,50000)==100000,"whole alternating");
        System.out.println("PASS frequency-capped window boundaries");
    }
}
