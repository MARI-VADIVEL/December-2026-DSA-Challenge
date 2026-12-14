import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        List<List<Integer>> actual = s.subsetsWithDup(new int[]{0, -1, -1});
        Set<List<Integer>> expected = Set.of(List.of(), List.of(-1), List.of(-1,-1),
                List.of(0), List.of(-1,0), List.of(-1,-1,0));
        if (actual.size() != 6 || !new HashSet<>(actual).equals(expected)) throw new AssertionError(actual);
        if (s.subsetsWithDup(new int[]{4,4,4}).size() != 4) throw new AssertionError("Multiplicity");
    }

}
