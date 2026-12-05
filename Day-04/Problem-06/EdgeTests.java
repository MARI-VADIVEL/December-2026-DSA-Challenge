class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.numberOfSubstrings("abca")==3)) throw new AssertionError("Case 1");
        if (!(s.numberOfSubstrings("aaa")==0)) throw new AssertionError("Case 2");
        if (!(s.numberOfSubstrings("abc")==1)) throw new AssertionError("Case 3");
        if (!(s.numberOfSubstrings("aaabc")==3)) throw new AssertionError("Case 4");
    }
}
