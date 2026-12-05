class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.divisorSubstrings(12012,2)==3)) throw new AssertionError("Case 1");
        if (!(s.divisorSubstrings(100,1)==1)) throw new AssertionError("Case 2");
        if (!(s.divisorSubstrings(11,1)==2)) throw new AssertionError("Case 3");
        if (!(s.divisorSubstrings(1000000000,10)==1)) throw new AssertionError("Case 4");
    }
}
