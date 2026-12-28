import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("relative sorting by priority");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int[] a = r.ints(18, 0, 12).toArray();
            int key = a[0];
            int[] expected = Arrays.stream(a).boxed()
                .sorted(Comparator.comparingInt(v -> v == key ? -1 : v))
                .mapToInt(Integer::intValue).toArray();
            check(Arrays.equals(expected, s.relativeSortArray(a, new int[]{key})));
        }
    }
}
