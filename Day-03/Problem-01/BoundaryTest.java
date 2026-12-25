import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        String a="a".repeat(249)+"b";check(s.reversePrefix(a,'b').equals("b"+"a".repeat(249)),"last index");check(s.reversePrefix(a,'c').equals(a),"absent at max size");String b="ab"+"c".repeat(248);check(s.reversePrefix(b,'a').equals(b),"first index");
        System.out.println("PASS prefix reversal boundaries");
    }
}
