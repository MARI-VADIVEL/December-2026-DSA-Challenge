class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.numTilePossibilities("Z") != 1) throw new AssertionError("One tile");
        if (s.numTilePossibilities("AAAAAAA") != 7) throw new AssertionError("One letter");
        if (s.numTilePossibilities("AB") != 4) throw new AssertionError("Two letters");
        if (s.numTilePossibilities("AAB") != 8) throw new AssertionError("Mixed counts");
    }

}
