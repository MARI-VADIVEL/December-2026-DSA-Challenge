import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.networkDelayTime(new int[][]{{1,2,8},{1,3,2},{3,2,3}},3,1)==5)) throw new AssertionError();
        if (!(s.networkDelayTime(new int[][]{{1,2,0}},2,1)==0)) throw new AssertionError();
        if (!(s.networkDelayTime(new int[][]{{1,2,1}},2,2)==-1)) throw new AssertionError();
    }
}
