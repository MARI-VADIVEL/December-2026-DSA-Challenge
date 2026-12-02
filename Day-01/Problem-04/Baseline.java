// AI-assisted comparison implementation.
// Arrange IDs by requested size, then split each run into complete groups. Valid input guarantees divisible run lengths. O(n log n) time and O(n) space.
import java.util.*;

class Baseline {
    public List<List<Integer>> groupThePeople(int[] sizes) {
        List<Integer> ids = new ArrayList<>();
        for (int id = 0; id < sizes.length; id++) ids.add(id);
        ids.sort(Comparator.comparingInt(id -> sizes[id]));
        List<List<Integer>> result = new ArrayList<>();
        for (int start = 0; start < ids.size();) {
            int end = start + sizes[ids.get(start)];
            result.add(new ArrayList<>(ids.subList(start, end)));
            start = end;
        }
        return result;
    }
}
