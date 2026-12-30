import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("doubling and alphabet wrap");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] ops=new int[48];
        Arrays.fill(ops,1);
        for (int i=1; i<=48; i++) {
            long half=1L<<(i-1);
            check(s.kthCharacter(half*2,ops)==(char)('a'+i%26));
            ops[i-1]=0;
            check(s.kthCharacter(half*2,ops)==s.kthCharacter(half,ops));
            ops[i-1]=1;
        }
    }
}
