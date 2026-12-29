import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("recent call translation");
    }

    public static void main(String[] args) {
        RecentCounter a=new RecentCounter(), b=new RecentCounter();
        int time=1;
        for (int i=0; i<3000; i++) {
            time+=new int[]{1,2999,3000,3001}[i%4];
            check(a.ping(time)==b.ping(time+500));
        }
    }
}
