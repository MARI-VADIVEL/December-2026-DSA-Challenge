class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.largestAltitude(new int[]{-4,6,-1}) == 2)) throw new AssertionError("Case 1");
        if (!(s.largestAltitude(new int[]{-8,-2}) == 0)) throw new AssertionError("Case 2");
        if (!(s.largestAltitude(new int[]{0}) == 0)) throw new AssertionError("Case 3");
        if (!(s.largestAltitude(new int[]{3,2}) == 5)) throw new AssertionError("Case 4");
    }
}
