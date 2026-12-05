class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.minimumRecolors("WWBBW",3)==1)) throw new AssertionError("Case 1");
        if (!(s.minimumRecolors("WW",2)==2)) throw new AssertionError("Case 2");
        if (!(s.minimumRecolors("B",1)==0)) throw new AssertionError("Case 3");
        if (!(s.minimumRecolors("WWBBB",3)==0)) throw new AssertionError("Case 4");
    }
}
