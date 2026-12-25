import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        int[] a=new int[20000],g=new int[20000];Arrays.fill(a,1000);Arrays.fill(g,1);check(s.maxSatisfied(a,g,10000)==10000000,"all grumpy");check(s.maxSatisfied(a,g,20000)==20000000,"full interval");Arrays.fill(g,0);check(s.maxSatisfied(a,g,1)==20000000,"all calm");
        System.out.println("PASS bookstore interval boundaries");
    }
}
