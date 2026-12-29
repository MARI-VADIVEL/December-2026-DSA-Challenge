import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("circular queue rotation");
    }

    public static void main(String[] args) {
        for (int k=1; k<=30; k++) {
            MyCircularQueue a=new MyCircularQueue(k), b=new MyCircularQueue(k);
            check(b.enQueue(0) && b.deQueue());
            for (int i=0; i<k; i++) check(a.enQueue(i) && b.enQueue(i));
            for (int i=0; i<100; i++) {
                check(a.Front()==b.Front() && a.Rear()==b.Rear());
                check(a.deQueue() && b.deQueue() && a.enQueue(i) && b.enQueue(i));
            }
        }
    }
}
