import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("median reflection");
    }

    public static void main(String[] args) {
        MedianFinder a=new MedianFinder(), b=new MedianFinder();
        Random r=new Random(31);
        for (int i=0; i<1000; i++) {
            int x=r.nextInt(101)-50;
            a.addNum(x);
            b.addNum(-x);
            check(a.findMedian()==-b.findMedian());
            if (i==0) check(a.findMedian()==x);
        }
    }
}
