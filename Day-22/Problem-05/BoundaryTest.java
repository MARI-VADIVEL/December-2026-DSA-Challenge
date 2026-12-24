class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        int[] zeros=new int[50000];
        check(new Solution().stoneGameIII(zeros).equals("Tie"),"maximum length zero scores");
        check(new Solution().stoneGameIII(new int[]{1000,1000,1000}).equals("Alice"),"take all positive stones");
        check(new Solution().stoneGameIII(new int[]{-1000,-1000}).equals("Tie"),"split two negative stones");
        check(new Solution().stoneGameIII(new int[]{-1000}).equals("Bob"),"one negative stone");
        System.out.println("PASS boundary cases");
    }
}
