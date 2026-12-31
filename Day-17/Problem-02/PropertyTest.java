import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("room reachability after a cut");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int cut=1; cut<29; cut++) {
            List<List<Integer>> rooms=new ArrayList<>();
            for (int i=0; i<30; i++) rooms.add(new ArrayList<>());
            for (int i=0; i<29; i++) if (i!=cut) rooms.get(i).add(i+1);
            check(!s.canVisitAllRooms(rooms));
            rooms.get(0).add(cut+1);
            check(s.canVisitAllRooms(rooms));
        }
    }
}
