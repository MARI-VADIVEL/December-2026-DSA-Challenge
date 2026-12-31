import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("seat reuse order");
    }

    public static void main(String[] args) {
        for (int n=1; n<=80; n++) {
            SeatManager m=new SeatManager(n);
            for (int i=1; i<=n; i++) check(m.reserve()==i);
            for (int step=2; step<=4; step++) {
                for (int i=n; i>=1; i-=step) m.unreserve(i);
                for (int i=1+(n-1)%step; i<=n; i+=step) check(m.reserve()==i);
            }
        }
    }
}
