class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        check(new Solution().getMaximumGenerated(0)==0,"zero length bound");
        check(new Solution().getMaximumGenerated(2)==1,"even recurrence");
        check(new Solution().getMaximumGenerated(3)==2,"odd recurrence");
        check(new Solution().getMaximumGenerated(100)==21,"maximum allowed n");
        System.out.println("PASS boundary cases");
    }
}
