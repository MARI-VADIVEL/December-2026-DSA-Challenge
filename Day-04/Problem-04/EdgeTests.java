class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maximumSubarraySum(new int[]{4,4,2,3},3)==9)) throw new AssertionError("Case 1");
        if (!(s.maximumSubarraySum(new int[]{5,5,5},2)==0)) throw new AssertionError("Case 2");
        if (!(s.maximumSubarraySum(new int[]{2,9},1)==9)) throw new AssertionError("Case 3");
        if (!(s.maximumSubarraySum(java.util.stream.IntStream.rangeClosed(1,100000).toArray(),100000)==5000050000L)) throw new AssertionError("Case 4");
    }
}
