class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.kthGrammar(1,1) == 0)) throw new AssertionError("Case 1");
        if (!(s.kthGrammar(4,6) == 0)) throw new AssertionError("Case 2");
        if (!(s.kthGrammar(3,2) == 1)) throw new AssertionError("Case 3");
        if (!(s.kthGrammar(30,1 << 29) == 1)) throw new AssertionError("Case 4");
    }
}
