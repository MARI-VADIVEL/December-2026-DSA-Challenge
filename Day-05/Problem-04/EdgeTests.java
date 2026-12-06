class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.waysToSplitArray(new int[]{4,-2,2}) == 2)) throw new AssertionError("Case 1");
        if (!(s.waysToSplitArray(new int[]{-5,-1}) == 0)) throw new AssertionError("Case 2");
        if (!(s.waysToSplitArray(new int[]{0,0}) == 1)) throw new AssertionError("Case 3");
        if (!(s.waysToSplitArray(java.util.stream.IntStream.generate(() -> 100000).limit(100000).toArray()) == 50000)) throw new AssertionError("Case 4");
    }
}
