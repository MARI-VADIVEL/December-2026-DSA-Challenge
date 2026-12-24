class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        int[] chain=new int[10000]; java.util.Arrays.fill(chain,1);
        check(new Solution().jump(chain)==9999,"one step per jump");
        java.util.Arrays.fill(chain,1000);
        check(new Solution().jump(chain)==10,"ten maximum-distance jumps");
        check(new Solution().jump(new int[]{1,3,0,0,0})==2,"reachable zero positions");
        System.out.println("PASS boundary cases");
    }
}
