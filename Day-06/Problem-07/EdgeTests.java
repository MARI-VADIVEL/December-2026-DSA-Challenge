class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.smallestDistancePair(new int[]{1,1,4,7},4) == 3)) throw new AssertionError("Case 1");
        if (!(s.smallestDistancePair(new int[]{7,1,4,1},6) == 6)) throw new AssertionError("Case 2");
        if (!(s.smallestDistancePair(new int[]{5,5,5},2) == 0)) throw new AssertionError("Case 3");
        if (!(s.smallestDistancePair(new int[]{0,1000000},1) == 1000000)) throw new AssertionError("Case 4");
    }
}
