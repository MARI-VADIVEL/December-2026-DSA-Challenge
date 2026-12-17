import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;

class CrossCheck {
    public static void main(String[] args) {
        Random rng = new Random(373);
        Solution s = new Solution();
        for (int trial = 0; trial < 150; trial++) {
            int[] a = rng.ints(4,-4,5).sorted().toArray();
            int[] b = rng.ints(5,-4,5).sorted().toArray();
            int k = 1 + rng.nextInt(20);
            List<Integer> sums = new ArrayList<>();
            Map<List<Integer>,Integer> available = new HashMap<>();
            for (int x : a) for (int y : b) {
                sums.add(x+y);
                available.merge(List.of(x,y), 1, Integer::sum);
            }
            sums.sort(Integer::compare);
            List<Integer> actual = new ArrayList<>();
            for (List<Integer> pair : s.kSmallestPairs(a,b,k)) {
                if (available.merge(pair,-1,Integer::sum) < 0) throw new AssertionError(pair);
                actual.add(pair.get(0)+pair.get(1));
            }
            actual.sort(Integer::compare);
            if (!actual.equals(sums.subList(0,k))) throw new AssertionError(trial);
        }
    }

}
