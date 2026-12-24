class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        int[] a=new int[100];java.util.Arrays.fill(a,400);
        check(new Solution().rob(a)==20000,"100 equal maximum houses");
        java.util.Arrays.fill(a,0);a[0]=400;a[99]=400;
        check(new Solution().rob(a)==800,"both endpoints can be robbed in the linear street");
        check(new Solution().rob(new int[]{400,400})==400,"adjacent maximums");
        System.out.println("PASS boundary cases");
    }
}
