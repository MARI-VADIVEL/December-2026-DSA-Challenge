class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.subarraysDivByK(new int[]{-1,2,1},3) == 1)) throw new AssertionError("Case 1");
        if (!(s.subarraysDivByK(new int[]{0,0},4) == 3)) throw new AssertionError("Case 2");
        if (!(s.subarraysDivByK(new int[]{-3},3) == 1)) throw new AssertionError("Case 3");
        if (!(s.subarraysDivByK(new int[]{1},2) == 0)) throw new AssertionError("Case 4");
    }
}
