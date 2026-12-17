import java.util.List;
import java.util.ArrayList;
import java.util.Random;

class CrossCheck {
    public static void main(String[] args) {
        Random rng = new Random(703);
        for (int k = 1; k <= 9; k++) {
            int[] initial = new int[k - 1];
            List<Integer> seen = new ArrayList<>();
            for (int ignored : initial) seen.add(0);
            KthLargest stream = new KthLargest(k, initial);
            for (int i = 0; i < 120; i++) {
                int value = rng.nextInt(31) - 15;
                seen.add(value);
                seen.sort(Integer::compare);
                if (stream.add(value) != seen.get(seen.size() - k)) throw new AssertionError(k);
            }
        }
    }

}
