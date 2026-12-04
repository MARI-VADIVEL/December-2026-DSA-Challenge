class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.areSentencesSimilar("we code today","we can code today"))) throw new AssertionError("Case 1");
        if (!(s.areSentencesSimilar("a a","a a"))) throw new AssertionError("Case 2");
        if (!(!s.areSentencesSimilar("a b c","a x b y c"))) throw new AssertionError("Case 3");
        if (!(!s.areSentencesSimilar("A","a"))) throw new AssertionError("Case 4");
    }
}
