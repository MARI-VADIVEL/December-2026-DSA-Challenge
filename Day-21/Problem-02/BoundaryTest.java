class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        int[] chain=new int[10000]; java.util.Arrays.fill(chain,1);
        check(new Solution().canJump(chain),"long chain");
        chain[9998]=0;
        check(!new Solution().canJump(chain),"last barrier");
        chain[0]=100000;
        check(new Solution().canJump(chain),"jump exceeds array bounds");
        System.out.println("PASS boundary cases");
    }
}
