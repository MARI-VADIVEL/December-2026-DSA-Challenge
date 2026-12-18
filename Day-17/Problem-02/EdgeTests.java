import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.canVisitAllRooms(List.of(List.of(1), List.of(0,2), List.of())))) throw new AssertionError();
        if (!(!s.canVisitAllRooms(List.of(List.of(), List.of(0))))) throw new AssertionError();
    }
}
