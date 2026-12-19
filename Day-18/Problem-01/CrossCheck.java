import java.util.*;

class CrossCheck {
    private static String letters(int i) {
        return "" + (char) ('A' + i / 26) + (char) ('A' + i % 26);
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random random = new Random(1436);
        for (int size = 1; size <= 100; size++) {
            List<List<String>> legs = new ArrayList<>();
            for (int i = 0; i < size; i++)
                legs.add(List.of("City" + letters(i), "City" + letters(i + 1)));
            Collections.shuffle(legs, random);
            if (!s.destCity(legs).equals("City" + letters(size))) throw new AssertionError(size);
        }
    }
}
