import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("parenthesis mirror symmetry");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask=0; mask<1024; mask++) {
            StringBuilder a=new StringBuilder(), b=new StringBuilder();
            for (int i=0; i<10; i++) {
                boolean open=(mask & (1<<i))!=0;
                a.append(open?'(':')');
                b.insert(0,open?')':'(');
            }
            check(s.longestValidParentheses(a.toString())==s.longestValidParentheses(b.toString()));
        }
    }
}
