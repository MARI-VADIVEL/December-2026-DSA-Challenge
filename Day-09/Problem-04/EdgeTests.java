class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.removeDuplicates("abbbaac",3).equals("c"))) {
            throw new AssertionError("Cascade");
        }
        if (!(s.removeDuplicates("aaaaa",2).equals("a"))) {
            throw new AssertionError("Leftover run");
        }
        if (!(s.removeDuplicates("aa",3).equals("aa"))) {
            throw new AssertionError("Large k");
        }
    }
}
