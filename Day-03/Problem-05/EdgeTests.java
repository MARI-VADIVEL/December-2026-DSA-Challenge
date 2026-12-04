class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.canChange("_L_R","L__R"))) throw new AssertionError("Case 1");
        if (!(!s.canChange("L_","_L"))) throw new AssertionError("Case 2");
        if (!(!s.canChange("_R","R_"))) throw new AssertionError("Case 3");
        if (!(!s.canChange("RL","LR"))) throw new AssertionError("Case 4");
        if (!(!s.canChange("__","_L"))) throw new AssertionError("Case 5");
        if (!(s.canChange("__","__"))) throw new AssertionError("Case 6");
    }
}
