class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maxSatisfied(new int[]{4,2,5,1},new int[]{1,0,1,1},2)==8)) throw new AssertionError("Case 1");
        if (!(s.maxSatisfied(new int[]{4,2},new int[]{0,0},1)==6)) throw new AssertionError("Case 2");
        if (!(s.maxSatisfied(new int[]{2,3},new int[]{1,1},2)==5)) throw new AssertionError("Case 3");
        if (!(s.maxSatisfied(new int[]{0},new int[]{1},1)==0)) throw new AssertionError("Case 4");
    }
}
