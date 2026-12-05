class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maxSubarrayLength(new int[]{1,2,1,1,3},2)==4)) throw new AssertionError("Case 1");
        if (!(s.maxSubarrayLength(new int[]{2,1,1},1)==2)) throw new AssertionError("Case 2");
        if (!(s.maxSubarrayLength(new int[]{7,7,7},2)==2)) throw new AssertionError("Case 3");
        if (!(s.maxSubarrayLength(new int[]{1},1)==1)) throw new AssertionError("Case 4");
    }
}
