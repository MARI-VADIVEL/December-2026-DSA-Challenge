import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        String a="abc".repeat(16666)+"ab";check(s.numberOfSubstrings(a)==1249925001,"every length at least three qualifies");check(s.numberOfSubstrings("a".repeat(49998)+"bc")==49998,"coverage at final position");check(s.numberOfSubstrings("ab".repeat(25000))==0,"missing c");
        System.out.println("PASS substring coverage boundaries");
    }
}
