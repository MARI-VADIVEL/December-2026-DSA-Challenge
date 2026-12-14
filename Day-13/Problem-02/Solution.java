import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        int[] values = nums.clone();
        Arrays.sort(values);
        List<List<Integer>> subsets = new ArrayList<>();
        collect(values, 0, new ArrayList<>(), subsets);
        return subsets;
    }

    private void collect(int[] values, int start, List<Integer> path,
                         List<List<Integer>> subsets) {
        subsets.add(new ArrayList<>(path));
        for (int i = start; i < values.length; i++) {
            if (i > start && values[i] == values[i - 1]) continue;
            path.add(values[i]);
            collect(values, i + 1, path, subsets);
            path.remove(path.size() - 1);
        }
    }
}
