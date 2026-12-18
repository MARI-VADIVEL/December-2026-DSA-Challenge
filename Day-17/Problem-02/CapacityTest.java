import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        List<List<Integer>> rooms = new ArrayList<>();
        for (int i = 0; i < 999; i++) rooms.add(List.of(i + 1));
        rooms.add(List.of(0));
        if (!s.canVisitAllRooms(rooms)) throw new AssertionError();
    }
}
