class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.shipWithinDays(new int[]{3,2,2,4},2) == 6)) throw new AssertionError("Case 1");
        if (!(s.shipWithinDays(new int[]{2,4,3},1) == 9)) throw new AssertionError("Case 2");
        if (!(s.shipWithinDays(new int[]{2,4,3},3) == 4)) throw new AssertionError("Case 3");
        if (!(s.shipWithinDays(new int[]{5},1) == 5)) throw new AssertionError("Case 4");
    }
}
