import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 512; mask++) {
            List<List<Integer>> rooms = new ArrayList<>();
            for (int from = 0; from < 3; from++) {
                List<Integer> keys = new ArrayList<>();
                for (int to = 0; to < 3; to++)
                    if ((mask & (1 << (3 * from + to))) != 0) keys.add(to);
                rooms.add(keys);
            }
            Set<Integer> reachable = new HashSet<>(List.of(0));
            for (int pass = 0; pass < 3; pass++)
                for (int room : new ArrayList<>(reachable)) reachable.addAll(rooms.get(room));
            if (s.canVisitAllRooms(rooms) != (reachable.size() == 3)) throw new AssertionError(mask);
        }
    }
}
