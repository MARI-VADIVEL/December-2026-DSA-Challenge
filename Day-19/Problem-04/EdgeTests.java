import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(!s.equationsPossible(new String[]{"a!=c","a==b","b==c"}))) throw new AssertionError();
        if (!(s.equationsPossible(new String[]{"a!=b","b!=c","a==c"}))) throw new AssertionError();
        if (!(!s.equationsPossible(new String[]{"a!=a"}))) throw new AssertionError();
    }
}
