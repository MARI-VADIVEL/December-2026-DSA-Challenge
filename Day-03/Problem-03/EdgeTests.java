class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maxDistance(new int[]{8,4,2},new int[]{9,5,5,3})==1)) throw new AssertionError("Case 1");
        if (!(s.maxDistance(new int[]{2},new int[]{2,2,2})==2)) throw new AssertionError("Case 2");
        if (!(s.maxDistance(new int[]{9},new int[]{1,1})==0)) throw new AssertionError("Case 3");
        if (!(s.maxDistance(new int[]{9,9,1},new int[]{2})==0)) throw new AssertionError("Case 4");
    }
}
