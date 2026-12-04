class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.findLengthOfShortestSubarray(new int[]{1,3,5,2,4})==2)) throw new AssertionError("Case 1");
        if (!(s.findLengthOfShortestSubarray(new int[]{7})==0)) throw new AssertionError("Case 2");
        if (!(s.findLengthOfShortestSubarray(new int[]{2,2,2})==0)) throw new AssertionError("Case 3");
        if (!(s.findLengthOfShortestSubarray(new int[]{4,3,2,1})==3)) throw new AssertionError("Case 4");
        if (!(s.findLengthOfShortestSubarray(new int[]{1,2,9,2,3})==1)) throw new AssertionError("Case 5");
    }
}
