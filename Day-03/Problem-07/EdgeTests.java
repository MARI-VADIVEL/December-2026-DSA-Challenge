class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maxSum(new int[]{2,4,8,10},new int[]{1,4,7,10})==24)) throw new AssertionError("Case 1");
        if (!(s.maxSum(new int[]{1,3},new int[]{2,5})==7)) throw new AssertionError("Case 2");
        if (!(s.maxSum(new int[]{1,2},new int[]{1,2})==3)) throw new AssertionError("Case 3");
        if (!(s.maxSum(new int[]{1,4,5,8},new int[]{3,4,7,8,10})==32)) throw new AssertionError("Case 4");
    }
}
