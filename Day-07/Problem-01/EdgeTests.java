import java.util.Arrays;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(Arrays.equals(s.relativeSortArray(new int[]{4,2,4,1,3},new int[]{4,3}),new int[]{4,4,3,1,2}))) throw new AssertionError("Case 1");
        if (!(Arrays.equals(s.relativeSortArray(new int[]{0,1000,0},new int[]{1000}),new int[]{1000,0,0}))) throw new AssertionError("Case 2");
        if (!(Arrays.equals(s.relativeSortArray(new int[]{7},new int[]{7}),new int[]{7}))) throw new AssertionError("Case 3");
    }
}
