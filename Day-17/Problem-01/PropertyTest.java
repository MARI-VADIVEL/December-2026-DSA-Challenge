import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("rectangle perimeter");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int h=1; h<=20; h++) for (int w=1; w<=20; w++) {
            int[][] a=new int[h][w], b=new int[h+2][w+2];
            for (int i=0; i<h; i++) {
                Arrays.fill(a[i],1);
                Arrays.fill(b[i+1],1,w+1,1);
            }
            check(s.islandPerimeter(a)==2*(h+w));
            check(s.islandPerimeter(b)==2*(h+w));
        }
    }
}
