import java.util.Arrays;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(Arrays.deepEquals(s.intervalIntersection(new int[][]{{1,4},{7,9}},new int[][]{{4,8}}),new int[][]{{4,4},{7,8}}))) throw new AssertionError("Case 1");
        if (!(s.intervalIntersection(new int[0][],new int[][]{{1,2}}).length==0)) throw new AssertionError("Case 2");
        if (!(Arrays.deepEquals(s.intervalIntersection(new int[][]{{1,3}},new int[][]{{2,3}}),new int[][]{{2,3}}))) throw new AssertionError("Case 3");
    }
}
