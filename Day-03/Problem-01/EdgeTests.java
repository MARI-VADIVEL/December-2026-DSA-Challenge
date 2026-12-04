class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.reversePrefix("abac",'b').equals("baac"))) throw new AssertionError("Case 1");
        if (!(s.reversePrefix("abcb",'b').equals("bacb"))) throw new AssertionError("Case 2");
        if (!(s.reversePrefix("abc",'z').equals("abc"))) throw new AssertionError("Case 3");
        if (!(s.reversePrefix("abc",'a').equals("abc"))) throw new AssertionError("Case 4");
    }
}
