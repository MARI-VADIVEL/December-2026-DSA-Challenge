import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int code = 0; code < 243; code++) {
            int[] values = new int[5];
            int digits = code;
            for (int i = 0; i < values.length; i++) {
                values[i] = digits % 3 - 1;
                digits /= 3;
            }
            Set<List<Integer>> expected = new HashSet<>();
            for (int mask = 0; mask < 32; mask++) {
                List<Integer> subset = new ArrayList<>();
                for (int i = 0; i < 5; i++) if ((mask & (1 << i)) != 0) subset.add(values[i]);
                Collections.sort(subset);
                expected.add(subset);
            }
            List<List<Integer>> actual = s.subsetsWithDup(values);
            if (actual.size() != expected.size() || !expected.equals(new HashSet<>(actual))) {
                throw new AssertionError(Arrays.toString(values));
            }
        }
    }

}
