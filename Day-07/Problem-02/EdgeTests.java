class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.haveConflict(new String[]{"09:15","10:00"},new String[]{"10:00","10:20"}))) throw new AssertionError("Case 1");
        if (!(!s.haveConflict(new String[]{"18:00","19:00"},new String[]{"17:15","17:59"}))) throw new AssertionError("Case 2");
        if (!(s.haveConflict(new String[]{"00:00","23:59"},new String[]{"11:11","11:11"}))) throw new AssertionError("Case 3");
    }
}
