class EdgeTests {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        MyCircularQueue q = new MyCircularQueue(2);
        check(q.isEmpty() && !q.deQueue() && q.Rear() == -1 && q.Front() == -1);
        check(q.enQueue(4) && q.enQueue(9) && q.isFull() && !q.enQueue(1));
        check(q.deQueue() && q.enQueue(7) && q.Front() == 9 && q.Rear() == 7);
        MyCircularQueue one = new MyCircularQueue(1);
        check(one.enQueue(0) && one.deQueue() && one.enQueue(8) && one.Front() == 8);
    }
}
