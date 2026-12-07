class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.smallestDivisor(new int[]{2,5,9},6) == 3)) throw new AssertionError("Case 1");
        if (!(s.smallestDivisor(new int[]{2,5,9},3) == 9)) throw new AssertionError("Case 2");
        if (!(s.smallestDivisor(new int[]{1,2},3) == 1)) throw new AssertionError("Case 3");
        if (!(s.smallestDivisor(java.util.stream.IntStream.generate(() -> 1000000).limit(50000).toArray(),50000) == 1000000)) throw new AssertionError("Case 4");
    }
}
