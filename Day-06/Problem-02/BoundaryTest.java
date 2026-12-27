import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("perfect squares: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        for(int root=46330;root<=46340;root++){int x=root*root;check(s.isPerfectSquare(x));check(!s.isPerfectSquare(x-1));check(!s.isPerfectSquare(x+1));}
        check(!s.isPerfectSquare(Integer.MAX_VALUE-1));
    }
}
