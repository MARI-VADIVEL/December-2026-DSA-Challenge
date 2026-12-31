import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("ladder allocation under scaling");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r=new Random(31);
        for (int t=0; t<150; t++) {
            int[] a=r.ints(25,1,100).toArray();
            int[] b=Arrays.stream(a).map(x->x*2).toArray();
            int k=t%6, bricks=t+1;
            int end=s.furthestBuilding(a,bricks,k);
            check(s.furthestBuilding(b,2*bricks,k)==end);
            check(s.furthestBuilding(a,bricks,k+1)>=end);
        }
    }
}
