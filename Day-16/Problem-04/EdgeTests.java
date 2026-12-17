import java.util.List;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        var repeated = s.kSmallestPairs(new int[]{1,1}, new int[]{2,2}, 4);
        if (repeated.size() != 4 || repeated.stream().anyMatch(p -> !p.equals(List.of(1,2)))) {
            throw new AssertionError(repeated);
        }
        var first = s.kSmallestPairs(new int[]{-1000000000,1000000000}, new int[]{-1000000000,1000000000}, 1);
        if (!first.equals(List.of(List.of(-1000000000,-1000000000)))) throw new AssertionError(first);
    }

}
