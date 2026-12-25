import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        check(s.minimumRecolors("W".repeat(100),100)==100,"full white");check(s.minimumRecolors("BW".repeat(50),99)==49,"near full alternating");check(s.minimumRecolors("W".repeat(99)+"B",1)==0,"last window");
        System.out.println("PASS fixed recolor window boundaries");
    }
}
