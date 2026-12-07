class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.singleNonDuplicate(new int[]{1,1,3,4,4,8,8}) == 3)) throw new AssertionError("Case 1");
        if (!(s.singleNonDuplicate(new int[]{7}) == 7)) throw new AssertionError("Case 2");
        if (!(s.singleNonDuplicate(new int[]{1,2,2}) == 1)) throw new AssertionError("Case 3");
        if (!(s.singleNonDuplicate(new int[]{1,1,2}) == 2)) throw new AssertionError("Case 4");
    }
}
