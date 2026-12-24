class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        check(new Solution().numSquares(10000)==1,"largest allowed n is a square");
        check(new Solution().numSquares(9999)==4,"9999 is 7 modulo 8 and needs four squares");
        check(new Solution().numSquares(9998)==3,"9998 = 99^2 + 14^2 + 1^2");
        check(new Solution().numSquares(9802)==2,"9802 = 99^2 + 1");
        System.out.println("PASS boundary cases");
    }
}
