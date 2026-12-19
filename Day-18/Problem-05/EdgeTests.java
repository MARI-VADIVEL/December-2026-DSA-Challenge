import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.minimumTime(3,new int[][]{{1,3},{2,3}},new int[]{4,2,3}) == 7)) throw new AssertionError();
        if (!(s.minimumTime(2,new int[0][],new int[]{1,9}) == 9)) throw new AssertionError();
    }
}
