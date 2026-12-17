import java.util.List;

class CapacityTest {
    public static void main(String[] args) {
        int[] a = new int[100000];
        int[] b = new int[100000];
        for (int i = 0; i < a.length; i++) {
            a[i] = i * 10000;
            b[i] = i;
        }
        var pairs = new Solution().kSmallestPairs(a,b,10000);
        if (pairs.size() != 10000) throw new AssertionError("Count");
        for (int i = 0; i < pairs.size(); i++) {
            if (!pairs.get(i).equals(List.of(0,i))) throw new AssertionError(i);
        }
    }

}
