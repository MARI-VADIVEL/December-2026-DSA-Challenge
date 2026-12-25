import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        int[] a=new int[100000];Arrays.fill(a,100000);check(s.countSubarrays(a,1000000000000000L)==5000049999L,"full array equals strict threshold");check(s.countSubarrays(a,100000)==0,"each singleton equals threshold");check(s.countSubarrays(a,100001)==100000,"only singletons");
        System.out.println("PASS score-bounded subarrays boundaries");
    }
}
