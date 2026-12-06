class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(java.util.Arrays.equals(s.leftRightDifference(new int[]{2,5,3}),new int[]{8,1,7}))) throw new AssertionError("Case 1");
        if (!(java.util.Arrays.equals(s.leftRightDifference(new int[]{9}),new int[]{0}))) throw new AssertionError("Case 2");
        if (!(java.util.Arrays.equals(s.leftRightDifference(new int[]{4,4,4}),new int[]{8,0,8}))) throw new AssertionError("Case 3");
    }
}
