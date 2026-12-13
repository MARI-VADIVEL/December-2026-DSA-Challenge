class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.kthCharacter(1,new int[]{1}) == 'a')) throw new AssertionError("Case 1");
        if (!(s.kthCharacter(6,new int[]{1,0,1}) == 'c')) throw new AssertionError("Case 2");
        if (!(s.kthCharacter(4,new int[]{1,0}) == 'b')) throw new AssertionError("Case 3");
        if (!(s.kthCharacter(1L << 26, java.util.stream.IntStream.range(0,26).map(i -> 1).toArray()) == 'a')) throw new AssertionError("Case 4");
    }
}
