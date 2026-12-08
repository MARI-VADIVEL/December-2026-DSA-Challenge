import java.util.Arrays;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(Arrays.equals(s.minInterval(new int[][]{{1,6},{2,3},{5,5}},new int[]{5,2,7,2}),new int[]{1,2,-1,2}))) throw new AssertionError("Case 1");
        if (!(Arrays.equals(s.minInterval(new int[][]{{3,3}},new int[]{2,3,4}),new int[]{-1,1,-1}))) throw new AssertionError("Case 2");
        if (!(Arrays.equals(s.minInterval(new int[][]{{1,10},{1,2}},new int[]{2,3,10}),new int[]{2,10,10}))) throw new AssertionError("Case 3");
    }
}
