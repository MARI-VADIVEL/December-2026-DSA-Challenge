import java.util.*;
class BoundaryTest {
    static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    
    public static void main(String[] args){
        Solution s=new Solution();
        String blanks="_".repeat(99999);check(s.canChange(blanks+"L","L"+blanks),"long leftward movement");check(!s.canChange("L"+blanks,blanks+"L"),"illegal rightward movement");check(s.canChange("R"+blanks,blanks+"R"),"long rightward movement");check(!s.canChange("R"+"_" .repeat(99998)+"L","L"+"_" .repeat(99998)+"R"),"crossing pieces");
        System.out.println("PASS piece movement boundaries");
    }
}
