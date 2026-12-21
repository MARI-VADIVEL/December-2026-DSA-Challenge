import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.distanceBetweenBusStops(new int[]{4,1,6,2},3,1)==6)) throw new AssertionError();
        if (!(s.distanceBetweenBusStops(new int[]{0},0,0)==0)) throw new AssertionError();
    }
}
