import java.util.Arrays;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(Arrays.deepEquals(s.insert(new int[][]{{1,2},{4,5},{8,9}},new int[]{2,7}),new int[][]{{1,7},{8,9}}))) throw new AssertionError("Case 1");
        if (!(Arrays.deepEquals(s.insert(new int[0][],new int[]{2,2}),new int[][]{{2,2}}))) throw new AssertionError("Case 2");
        if (!(Arrays.deepEquals(s.insert(new int[][]{{2,3}},new int[]{5,6}),new int[][]{{2,3},{5,6}}))) throw new AssertionError("Case 3");
        if (!(Arrays.deepEquals(s.insert(new int[][]{{4,5}},new int[]{1,2}),new int[][]{{1,2},{4,5}}))) throw new AssertionError("Case 4");
    }
}
