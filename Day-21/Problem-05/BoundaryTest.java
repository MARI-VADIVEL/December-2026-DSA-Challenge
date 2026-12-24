class BoundaryTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    public static void main(String[] args) {
        int[][] courses=new int[10000][2];
        for(int i=0;i<courses.length;i++){courses[i][0]=1;courses[i][1]=10000;}
        check(new Solution().scheduleCourse(courses)==10000,"all courses exactly fit");
        for(int[] c:courses){c[0]=10000;c[1]=10000;}
        check(new Solution().scheduleCourse(courses)==1,"repeated full deadline");
        check(new Solution().scheduleCourse(new int[][]{{6,5},{2,5},{3,5}})==2,"reject infeasible long course");
        System.out.println("PASS boundary cases");
    }
}
