class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        check(new Solution().numDecodings("10".repeat(50))==1,"100 digits with forced pairs");
        check(new Solution().numDecodings("10".repeat(49)+"30")==0,"invalid final zero");
        check(new Solution().numDecodings("27")==1,"pair exceeds 26");
        check(new Solution().numDecodings("11106")==2,"zero inside otherwise ambiguous prefix");
        System.out.println("PASS boundary cases");
    }
}
