import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("grammar siblings");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n=1; n<=14; n++) for (int k=1; k<=(1<<(n-1)); k++) {
            int parent=s.kthGrammar(n,k);
            check(s.kthGrammar(n+1,2*k-1)==parent);
            check(s.kthGrammar(n+1,2*k)==1-parent);
        }
    }
}
