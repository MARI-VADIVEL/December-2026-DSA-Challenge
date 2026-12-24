class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        int[][] disjoint=new int[100000][2];
        for(int i=0;i<disjoint.length;i++){disjoint[i][0]=2*i;disjoint[i][1]=2*i+1;}
        check(new Solution().findMinArrowShots(disjoint)==100000,"disjoint intervals");
        check(new Solution().findMinArrowShots(new int[][]{{-2,0},{0,2},{0,0}})==1,"closed endpoint equality");
        check(new Solution().findMinArrowShots(new int[][]{{-2147483648,-1},{0,2147483647}})==2,"extreme integer coordinates");
        System.out.println("PASS boundary cases");
    }
}
