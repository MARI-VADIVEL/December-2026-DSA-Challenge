class EdgeTests {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.predictPartyVictory("DRR").equals("Radiant"));
        check(s.predictPartyVictory("D").equals("Dire"));
        check(s.predictPartyVictory("RD").equals("Radiant"));
        check(s.predictPartyVictory("DR").equals("Dire"));
    }
}
