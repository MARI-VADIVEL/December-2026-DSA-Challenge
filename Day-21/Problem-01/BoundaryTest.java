class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        int[] many=new int[100000]; java.util.Arrays.fill(many,5);
        check(new Solution().lemonadeChange(many),"all five-dollar bills");
        check(!new Solution().lemonadeChange(new int[]{5,10,20}),"insufficient five-dollar bills");
        check(new Solution().lemonadeChange(new int[]{5,5,5,5,10,20,10,10}),"prefer ten plus five, retain fives");
        System.out.println("PASS boundary cases");
    }
}
