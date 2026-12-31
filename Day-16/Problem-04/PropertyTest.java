import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("pair sums with ties");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a={-3,-3,1,2}, b={-1,0,0,5};
        List<Integer> sums=new ArrayList<>();
        for (int x:a) for (int y:b) sums.add(x+y);
        Collections.sort(sums);
        for (int k=1; k<=sums.size(); k++) {
            List<Integer> got=new ArrayList<>();
            for (List<Integer> pair:s.kSmallestPairs(a,b,k)) got.add(pair.get(0)+pair.get(1));
            Collections.sort(got);
            check(got.equals(sums.subList(0,k)));
        }
    }
}
