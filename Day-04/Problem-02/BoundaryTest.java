import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        check(s.divisorSubstrings(1000000000,9)==1,"nine digit window with zeros");check(s.divisorSubstrings(111111111,3)==7,"repeated divisors");check(s.divisorSubstrings(1000000000,1)==1,"skip zero digits");
        System.out.println("PASS digit window boundaries");
    }
}
