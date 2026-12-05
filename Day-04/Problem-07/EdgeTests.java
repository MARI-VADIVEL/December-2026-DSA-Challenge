class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.countSubarrays(new int[]{2,1,3},8)==4)) throw new AssertionError("Case 1");
        if (!(s.countSubarrays(new int[]{1},1)==0)) throw new AssertionError("Case 2");
        if (!(s.countSubarrays(new int[]{3,3},12)==2)) throw new AssertionError("Case 3");
        if (!(s.countSubarrays(java.util.stream.IntStream.range(0,100000).map(i -> 1).toArray(),1000000000000000L)==5000050000L)) throw new AssertionError("Case 4");
    }
}
