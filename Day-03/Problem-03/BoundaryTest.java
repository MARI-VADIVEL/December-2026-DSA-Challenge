import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        int[] a=new int[100000],b=new int[100000];Arrays.fill(a,100000);Arrays.fill(b,100000);check(s.maxDistance(a,b)==99999,"all equal");Arrays.fill(b,1);check(s.maxDistance(a,b)==0,"no pair");check(s.maxDistance(new int[]{1},b)==99999,"single left value");
        System.out.println("PASS maximum distance boundaries");
    }
}
