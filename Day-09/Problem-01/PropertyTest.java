import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("case cancellation");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String word = "abBAzXyY";
        for (int i=0; i<=word.length(); i++) {
            for (char c='a'; c<='z'; c++) {
                String input = word.substring(0,i) + c + Character.toUpperCase(c) + word.substring(i);
                check(s.makeGood(input).equals("zX"));
            }
        }
    }
}
