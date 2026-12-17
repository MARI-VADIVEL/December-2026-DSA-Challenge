class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.furthestBuilding(new int[]{8,8,4},0,0) != 2) throw new AssertionError("Free moves");
        if (s.furthestBuilding(new int[]{1,6},5,0) != 1) throw new AssertionError("Exact payment");
        if (s.furthestBuilding(new int[]{1,2,10},1,1) != 2) throw new AssertionError("Move ladder");
        if (s.furthestBuilding(new int[]{2,9},6,0) != 0) throw new AssertionError("First jump");
    }

}
