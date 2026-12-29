import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("senate party symmetry");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask=0; mask<1024; mask++) {
            StringBuilder a=new StringBuilder(), b=new StringBuilder();
            for (int i=0; i<10; i++) {
                boolean first=(mask & (1<<i))!=0;
                a.append(first?'R':'D');
                b.append(first?'D':'R');
            }
            check(!s.predictPartyVictory(a.toString()).equals(s.predictPartyVictory(b.toString())));
        }
    }
}
