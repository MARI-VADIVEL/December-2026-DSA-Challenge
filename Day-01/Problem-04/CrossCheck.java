import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Random random = new Random(1282);
        Solution solution = new Solution();
        for (int trial = 0; trial < 200; trial++) {
            List<Integer> requests = new ArrayList<>();
            for (int group = 0; group < 8; group++) {
                int size = 1 + random.nextInt(5);
                for (int member = 0; member < size; member++) requests.add(size);
            }
            Collections.shuffle(requests, random);
            int[] values = requests.stream().mapToInt(Integer::intValue).toArray();
            RegressionTest.validate(values, new Baseline().groupThePeople(values));
            RegressionTest.validate(values, solution.groupThePeople(values));
        }
    }
}
