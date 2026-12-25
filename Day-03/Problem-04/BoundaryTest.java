import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        String a="a ".repeat(49)+"aa";check(s.areSentencesSimilar(a,"aa"),"suffix only at max length");check(s.areSentencesSimilar("a a","a b a"),"repeated boundary");check(!s.areSentencesSimilar("a b c","a x b y c"),"two gaps");check(!s.areSentencesSimilar("A a","A A"),"case");
        System.out.println("PASS sentence insertion boundaries");
    }
}
