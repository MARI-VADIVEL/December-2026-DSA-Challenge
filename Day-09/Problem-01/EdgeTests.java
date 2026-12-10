class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.makeGood("abBAx").equals("x"))) {
            throw new AssertionError("Cascade");
        }
        if (!(s.makeGood("aa").equals("aa"))) {
            throw new AssertionError("Same case");
        }
        if (!(s.makeGood("Zz").isEmpty())) {
            throw new AssertionError("Empty result");
        }
    }
}
