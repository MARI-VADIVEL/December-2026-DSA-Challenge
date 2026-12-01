// AI-assisted reference solution for Java 17.
import java.util.*;

class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        Map<Integer, List<Integer>> pending = new HashMap<>();
        List<List<Integer>> groups = new ArrayList<>();
        for (int id = 0; id < groupSizes.length; id++) {
            int size = groupSizes[id];
            List<Integer> group = pending.computeIfAbsent(size, key -> new ArrayList<>());
            group.add(id);
            if (group.size() == size) {
                groups.add(group);
                pending.remove(size);
            }
        }
        return groups;
    }
}
