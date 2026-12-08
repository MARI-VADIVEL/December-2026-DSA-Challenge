import java.util.Arrays;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(Arrays.deepEquals(s.merge(new int[][]{{4,7},{1,4},{9,9}}),new int[][]{{1,7},{9,9}}))) throw new AssertionError("Case 1");
        if (!(Arrays.deepEquals(s.merge(new int[][]{{1,10},{2,3},{7,12}}),new int[][]{{1,12}}))) throw new AssertionError("Case 2");
        if (!(Arrays.deepEquals(s.merge(new int[][]{{1,1},{2,2}}),new int[][]{{1,1},{2,2}}))) throw new AssertionError("Case 3");
    }
}
